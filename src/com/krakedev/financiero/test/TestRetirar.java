package com.krakedev.financiero.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.finfnciero.servicios.Banco;

public class TestRetirar {

    @Test
    public void testRetiroValido() {
        Banco banco = new Banco();
        Cuenta cuenta = banco.crearCuenta(new Cliente("1712345678", "Fernando", "Silva"));
        banco.depositar(200, cuenta);

        boolean resultado = banco.retirar(50, cuenta);

        assertTrue(resultado);
        assertEquals(150.0, cuenta.getSaldoActual(), 0.001);
    }

    @Test
    public void testRetiroTodoElSaldo() {
        Banco banco = new Banco();
        Cuenta cuenta = banco.crearCuenta(new Cliente("1712345678", "Fernando", "Silva"));
        banco.depositar(100, cuenta);

        boolean resultado = banco.retirar(100, cuenta);

        assertTrue(resultado);
        assertEquals(0.0, cuenta.getSaldoActual(), 0.001);
    }

    @Test
    public void testRetiroMontoCero() {
        Banco banco = new Banco();
        Cuenta cuenta = banco.crearCuenta(new Cliente("1712345678", "Fernando", "Silva"));
        banco.depositar(100, cuenta);

        boolean resultado = banco.retirar(0, cuenta);

        assertFalse(resultado);
        assertEquals(100.0, cuenta.getSaldoActual(), 0.001);
    }

    @Test
    public void testRetiroMontoNegativo() {
        Banco banco = new Banco();
        Cuenta cuenta = banco.crearCuenta(new Cliente("1712345678", "Fernando", "Silva"));
        banco.depositar(100, cuenta);

        boolean resultado = banco.retirar(-10, cuenta);

        assertFalse(resultado);
        assertEquals(100.0, cuenta.getSaldoActual(), 0.001);
    }

    @Test
    public void testRetiroMayorAlSaldo() {
        Banco banco = new Banco();
        Cuenta cuenta = banco.crearCuenta(new Cliente("1712345678", "Fernando", "Silva"));
        banco.depositar(100, cuenta);

        boolean resultado = banco.retirar(150, cuenta);

        assertFalse(resultado);
        assertEquals(100.0, cuenta.getSaldoActual(), 0.001);
    }
}
