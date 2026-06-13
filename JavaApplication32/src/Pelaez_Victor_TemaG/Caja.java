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
public class Caja {
    private int nroCaja;
    private List<DetalleCaja> renglones;
    
    public Caja(int nroCaja) {
        this.nroCaja = nroCaja;
        this.renglones = new ArrayList<>();
    }

    public void agregarRenglon(DetalleCaja renglon) {
        this.renglones.add(renglon);
    }

    public double calcularTotalCaja() {
        double total = 0;
        for (DetalleCaja r : renglones) {
            total += r.getSubtotal();
        }
        return total;
    }

    public int getNroCaja() { return nroCaja; }
    public List<DetalleCaja> getRenglones() { return renglones; }
}
    

