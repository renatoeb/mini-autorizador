package com.vr.miniautorizador.integration;

import com.vr.miniautorizador.application.usecases.AutorizarTransacaoUseCase;
import com.vr.miniautorizador.application.usecases.CadastrarCartaoUseCase;
import com.vr.miniautorizador.application.usecases.ConsultarSaldoUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
@SpringBootTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
class AutorizacaoIntegrationTest {

    @Container
    static final MySQLContainer<?> mysql = new MySQLContainer<>("mysql:8.0")
            .withDatabaseName("miniautorizador");

    @DynamicPropertySource
    static void dbProps(DynamicPropertyRegistry registry) {
        if (!mysql.isRunning()) mysql.start();
        registry.add("spring.datasource.url", mysql::getJdbcUrl);
        registry.add("spring.datasource.username", mysql::getUsername);
        registry.add("spring.datasource.password", mysql::getPassword);
    }

    @Autowired CadastrarCartaoUseCase cadastrar;
    @Autowired ConsultarSaldoUseCase saldo;
    @Autowired AutorizarTransacaoUseCase autorizar;
    @Autowired JdbcTemplate jdbc;

    @BeforeEach
    void resetDbAndSeed() {
        jdbc.execute("DELETE FROM transacao");
        jdbc.execute("DELETE FROM cartao");
        cadastrar.cadastrar("6549873025634501", "1234");
    }

    @Test
    void fluxo_basico_autorizacao() {
        autorizar.autorizar("6549873025634501", "1234", new BigDecimal("10.00"));
        assertThat(saldo.consultar("6549873025634501")).isEqualByComparingTo("490.00");
    }

    @Test
    void concorrencia_debito_duplo() throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        CountDownLatch latch = new CountDownLatch(2);

        Runnable r = () -> {
            try {
                autorizar.autorizar("6549873025634501", "1234", new BigDecimal("300.00"));
            } finally {
                latch.countDown();
            }
        };

        pool.submit(r);
        pool.submit(r);
        latch.await();

        var restante = saldo.consultar("6549873025634501");
        assertThat(restante).isEqualByComparingTo("200.00");
    }
}
