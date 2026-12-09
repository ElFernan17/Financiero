package com.krakedev.financiero.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.finfnciero.servicios.Banco;

public class TestDepositar {

    @Test
    public void testDepositoValido() {
        Banco banco = new Banco();
        Cuenta cuenta = banco.crearCuenta(new Cliente("1712345678", "Fernando", "Silva"));

        boolean resultado = banco.depositar(100, cuenta);

        assertTrue(resultado);
        assertEquals(100.0, cuenta.getSaldoActual(), 0.001);
    }

    @Test
    public void testDepositoMontoCero() {
        Banco banco = new Banco();
        Cuenta cuenta = banco.crearCuenta(new Cliente("1712345678", "Fernando", "Silva"));

        boolean resultado = banco.depositar(0, cuenta);

        assertFalse(resultado);
        assertEquals(0.0, cuenta.getSaldoActual(), 0.001);
    }

    @Test
    public void testDepositoMontoNegativo() {
        Banco banco = new Banco();
        Cuenta cuenta = banco.crearCuenta(new Cliente("1712345678", "Fernando", "Silva"));

        boolean resultado = banco.depositar(-50, cuenta);

        assertFalse(resultado);
        assertEquals(0.0, cuenta.getSaldoActual(), 0.001);
    }
}
