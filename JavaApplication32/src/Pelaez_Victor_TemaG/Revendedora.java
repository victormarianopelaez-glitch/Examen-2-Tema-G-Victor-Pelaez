/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pelaez_Victor_TemaG;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Victor
 */
public class Revendedora {
private int nroRevendedora;
    private String nombre;
    private double saldoCuenta; 
    private List<Pedido> pedidos; 

    public Revendedora(int nroRevendedora, String nombre, double saldoInicial) {
        this.nroRevendedora = nroRevendedora;
        this.nombre = nombre;
        this.saldoCuenta = saldoInicial;
        this.pedidos = new ArrayList<>();
    }

    public void hacerPedido(Pedido p) {
        this.pedidos.add(p);
    }

    public void abonarA(Revendedora otraRevendedora, double monto) {
        if (monto > this.saldoCuenta) {
            throw new IllegalArgumentException("Saldo insuficiente en cuenta.");
        }
        this.saldoCuenta -= monto;
        otraRevendedora.recibirAbono(monto);
    }

    public void recibirAbono(double monto) {
        this.saldoCuenta += monto;
    }
    
    public void depositarDinero(double monto) {
        this.saldoCuenta += monto;
    }

    public void retirarDinero(double monto) throws Exception {
    if (monto > this.saldoCuenta) {
            
            throw new Exception("Su cuenta no tiene saldo.");
        }
        this.saldoCuenta -= monto;
    }
    
    public void transferirDinero(Revendedora destino, double monto) throws Exception {
        if (monto > this.saldoCuenta) {
            throw new Exception("Saldo insuficiente para transferir.");
        }
        this.saldoCuenta -= monto;
        destino.depositarDinero(monto);
    }
    public double convertirMoneda(String montoString) {
        return Double.parseDouble(montoString);
    }

    public void pagoDemorado() throws InterruptedException {
        Thread.sleep(65);
    }
    public int getNroRevendedora() { return nroRevendedora; }
    public String getNombre() { return nombre; }
    public double getSaldoCuenta() { return saldoCuenta; }
    public List<Pedido> getPedidos() { return pedidos; }    
}
