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
public class Vehiculo {
private String patente;
    private String modelo;
    private String gpsPosicion;
    private List<Pedido> pedidosCargados; 

    public Vehiculo(String patente, String modelo) {
        this.patente = patente;
        this.modelo = modelo;
        this.pedidosCargados = new ArrayList<>();
        this.gpsPosicion = "Coordenadas Iniciales (Deposito)";
    }

    public void seguirVehiculo() {
        System.out.println("Vehiculo " + patente + " en posición GPS: " + gpsPosicion);
    }

    public void cargarPedido(Pedido p) {
        this.pedidosCargados.add(p);
    }

    public void descargarPedido(Pedido p) {
        this.pedidosCargados.remove(p);
    }
}
