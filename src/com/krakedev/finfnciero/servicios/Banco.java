package com.krakedev.finfnciero.servicios;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;

public class Banco {
    private int ultimoCodigo = 1000;

    public Banco() {
    }

    public int getUltimoCodigo() {
        return ultimoCodigo;
    }

    public void setUltimoCodigo(int ultimoCodigo) {
        this.ultimoCodigo = ultimoCodigo;
    }

    public Cuenta crearCuenta(Cliente cliente) {
        String codigoStr = ultimoCodigo + "";
        ultimoCodigo++;
        Cuenta cuenta = new Cuenta(codigoStr);
        cuenta.setPropietario(cliente);
        return cuenta;
    }
    
    public boolean depositar(double monto, Cuenta cuenta) {
        if (cuenta == null || monto <= 0) {
            return false;
        }
        cuenta.setSaldoActual(cuenta.getSaldoActual() + monto);
        return true;
    }

    public boolean retirar(double monto, Cuenta cuenta) {
        if (cuenta == null || monto <= 0 || monto > cuenta.getSaldoActual()) {
            return false;
        }
        cuenta.setSaldoActual(cuenta.getSaldoActual() - monto);
        return true;
    }

    public boolean transferir(Cuenta origen, Cuenta destino, double monto) {
        if (origen == null || destino == null) {
            return false;
        }
        // Si el retiro falla (monto inválido o sin saldo), no se deposita nada
        if (!retirar(monto, origen)) {
            return false;
        }
        return depositar(monto, destino);
    }
    
}