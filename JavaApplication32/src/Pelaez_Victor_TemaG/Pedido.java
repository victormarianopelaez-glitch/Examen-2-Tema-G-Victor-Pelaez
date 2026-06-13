/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pelaez_Victor_TemaG;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Victor
 */
public class Pedido {
private int nro;
    private LocalDate fechaIngreso;
    private LocalDate fechaEntrega;
    private LocalDate fechaPago;
    private int cantCajas;
    private String domicilio;
    private String qr;
    private double importe;
    private boolean pagado;

    private Campaña campana; 
    private Revendedora revendedora; 
    private List<Caja> cajas; 


    public Pedido(int nro, String domicilio, String qr, Campaña campana, Revendedora revendedora) {
        this.nro = nro;
        this.domicilio = domicilio;
        this.qr = qr;
        this.campana = campana;
        this.revendedora = revendedora;
        this.cajas = new ArrayList<>();
        this.fechaIngreso = LocalDate.now();
        this.pagado = false;
    }

    public void agregarCaja(Caja caja) {
        this.cajas.add(caja);
        this.cantCajas = cajas.size();
        this.importe += caja.calcularTotalCaja(); 
    }

    public boolean hayPedido(Campaña c) {
        return this.campana.getNroCampana() == c.getNroCampana();
    }


    public List<Pedido> listarPedidos(Revendedora r) {
        return r.getPedidos();
    }

    // Getters y Setters
    public String getQr() { return qr; }
    public String getDomicilio() { return domicilio; }
    public List<Caja> getCajas() { return cajas; }    
}
