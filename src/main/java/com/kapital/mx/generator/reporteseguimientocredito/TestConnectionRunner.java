package com.kapital.mx.generator.reporteseguimientocredito;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

@Component
@RequiredArgsConstructor
public class TestConnectionRunner implements CommandLineRunner {

    private final DataSource dataSource;

    @Override
    public void run(String... args) throws Exception {
        var conn = dataSource.getConnection();

        System.out.println("Conexion exitosa a: " + conn.getCatalog());

        conn.close();

    }
}
