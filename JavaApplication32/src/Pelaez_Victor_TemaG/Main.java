/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Pelaez_Victor_TemaG;

import java.time.LocalDate;

/**
 *
 * @author Victor
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println(" INICIANDO SECUENCIA A: CREAR PEDIDO");

        Campaña campana6 = new Campaña(6, LocalDate.of(2024, 6, 1), LocalDate.of(2024, 6, 25), 0.0, true);
        Revendedora revendedora = new Revendedora(101, "Maria Perez", 0.0);

        Producto prod1 = new Producto("P01", "Esmalte Rojo", "Uñas", 15.0, 800.0, 400.0);
        Producto prod2 = new Producto("P02", "Crema de Manos", "Piel", 250.0, 1500.0, 700.0);
        Producto prod3 = new Producto("P03", "Perfume Floral", "Cuerpo", 100.0, 5000.0, 2500.0);


        Pedido nuevoPedido = new Pedido(1, "Calle Falsa 123, Ciudad", "QR-999-XYZ", campana6, revendedora);

        Caja caja1 = new Caja(1);
        caja1.agregarRenglon(new DetalleCaja(20, prod1)); // 20 esmaltes
        caja1.agregarRenglon(new DetalleCaja(5, prod2));  // 5 cremas
        caja1.agregarRenglon(new DetalleCaja(2, prod3));  // 2 perfumes

        nuevoPedido.agregarCaja(caja1);
        revendedora.hacerPedido(nuevoPedido);

        System.out.println("¡Secuencia A completada! Pedido creado con exito.");
        System.out.println("Total a pagar por el pedido: $" + caja1.calcularTotalCaja());


        System.out.println("\n");
        System.out.println(" INICIANDO SECUENCIA B: ESCANEO Y ENTREGA");

        Vehiculo camioneta = new Vehiculo("AB123CD", "Ford Transit");
        Transportista transportista = new Transportista("Juan Camionero", 505, "1122334455", camioneta);
        
        camioneta.cargarPedido(nuevoPedido);

        // --- INICIA LA INTERACCIÓN PEDIDA POR EL PROFE JUANJO ---

        String qrEscaneadoPorIU = "QR-999-XYZ"; 
        System.out.println("[IU Scanner] -> Bip! Codigo leido: " + qrEscaneadoPorIU);

        Pedido pedidoEncontrado = null;
        if (nuevoPedido.getQr().equals(qrEscaneadoPorIU)) {
            pedidoEncontrado = nuevoPedido;
        }

        if (pedidoEncontrado != null) {
            transportista.escanearPedido(pedidoEncontrado);

            System.out.println("[IU Screen] -> NAVEGACION GPS CONFIGURADA HACIA:");
            System.out.println("[IU Screen] -> DESTINO: " + pedidoEncontrado.getDomicilio());
        } else {
            System.out.println("[IU Screen] -> ERROR: Pedido no encontrado en el sistema.");
        }
        
       }
    }
    

