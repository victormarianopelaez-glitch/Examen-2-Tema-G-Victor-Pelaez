/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pelaez_Victor_TemaG;

import java.time.LocalDate;

/**
 *
 * @author Victor
 */
public class Campaña {
    private int nroCampana;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double monto;
    private boolean estadoActiva;

    public Campaña(int nroCampana, LocalDate fechaInicio, LocalDate fechaFin, double monto, boolean estadoActiva) {
        this.nroCampana = nroCampana;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.monto = monto;
        this.estadoActiva = estadoActiva;
    }

    public int getNroCampana() { return nroCampana; }
    public boolean isEstadoActiva() { return estadoActiva; }
    
}
