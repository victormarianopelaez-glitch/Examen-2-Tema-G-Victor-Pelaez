/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pelaez_Victor_TemaG;

/**
 *
 * @author Victor
 */
public class Transportista {
private String nombreCompleto;
    private int nroTransportista;
    private String whatsapp;
    private Vehiculo vehiculoAsignado;

    public Transportista(String nombreCompleto, int nroTransportista, String whatsapp, Vehiculo vehiculoAsignado) {
        this.nombreCompleto = nombreCompleto;
        this.nroTransportista = nroTransportista;
        this.whatsapp = whatsapp;
        this.vehiculoAsignado = vehiculoAsignado;
    }

  
    public void escanearPedido(Pedido p) {
        System.out.println("=== ESCANEANDO QR: " + p.getQr() + " ===");
        System.out.println("Destino final de la entrega: " + p.getDomicilio());
        System.out.println("Cantidad de cajas a bajar del camion: " + p.getCajas().size());
    }    
}
