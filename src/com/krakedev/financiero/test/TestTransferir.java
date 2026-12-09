package com.krakedev.financiero.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.finfnciero.servicios.Banco;

public class TestTransferir {

    @Test
    public void testTransferenciaExitosa() {
        Banco banco = new Banco();
        Cliente cliente = new Cliente("1712345678", "Fernando", "Silva");
        Cuenta origen = banco.crearCuenta(cliente);
        Cuenta destino = banco.crearCuenta(cliente);
        banco.depositar(500, origen);

        boolean resultado = banco.transferir(origen, destino, 200);

        assertTrue(resultado);
        assertEquals(300.0, origen.getSaldoActual(), 0.001);
        assertEquals(200.0, destino.getSaldoActual(), 0.001);
    }

    @Test
    public void testTransferenciaSaldoInsuficiente() {
        Banco banco = new Banco();
        Cliente cliente = new Cliente("1712345678", "Fernando", "Silva");
        Cuenta origen = banco.crearCuenta(cliente);
        Cuenta destino = banco.crearCuenta(cliente);
        banco.depositar(100, origen);

        boolean resultado = banco.transferir(origen, destino, 500);

        assertFalse(resultado);
        assertEquals(100.0, origen.getSaldoActual(), 0.001);
        assertEquals(0.0, destino.getSaldoActual(), 0.001);
    }

    @Test
    public void testTransferenciaMontoInvalido() {
        Banco banco = new Banco();
        Cliente cliente = new Cliente("1712345678", "Fernando", "Silva");
        Cuenta origen = banco.crearCuenta(cliente);
        Cuenta destino = banco.crearCuenta(cliente);
        banco.depositar(100, origen);

        assertFalse(banco.transferir(origen, destino, 0));
        assertFalse(banco.transferir(origen, destino, -20));
        assertEquals(100.0, origen.getSaldoActual(), 0.001);
        assertEquals(0.0, destino.getSaldoActual(), 0.001);
    }
}