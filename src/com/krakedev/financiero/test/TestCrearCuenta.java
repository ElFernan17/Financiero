package com.krakedev.financiero.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.finfnciero.servicios.Banco;

public class TestCrearCuenta {

    @Test
    public void testCodigosConsecutivos() {
        Banco banco = new Banco();
        Cliente cliente = new Cliente("1712345678", "Fernando", "Silva");

        Cuenta c1 = banco.crearCuenta(cliente);
        Cuenta c2 = banco.crearCuenta(cliente);
        Cuenta c3 = banco.crearCuenta(cliente);

        assertEquals("1000", c1.getId());
        assertEquals("1001", c2.getId());
        assertEquals("1002", c3.getId());
    }

    @Test
    public void testValoresIniciales() {
        Banco banco = new Banco();
        Cliente cliente = new Cliente("1712345678", "Fernando", "Silva");

        Cuenta cuenta = banco.crearCuenta(cliente);

        assertEquals(0.0, cuenta.getSaldoActual(), 0.001);
        assertEquals("A", cuenta.getTipo());
        assertSame(cliente, cuenta.getPropietario());
    }
}