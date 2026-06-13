/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pelaez_Victor_TemaG;

/**
 *
 * @author Victor
 */
import java.util.Arrays;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;


@RunWith(value = Parameterized.class)
public class parameterRevendedoraTest {
    private double montoRetirar;
    private Revendedora revendedora;
    private double montoEsperado;

    
    public parameterRevendedoraTest(double montoRetirar, Revendedora revendedora, double montoEsperado) {
        this.montoRetirar = montoRetirar;
        this.revendedora = revendedora;
        this.montoEsperado = montoEsperado;
    }

    
    @Parameters
    public static Iterable<Object[]> tomarDatos() {

        Revendedora cRev1 = new Revendedora(1,"Revendedora 1", 1000.0); 
        Revendedora cRev2 = new Revendedora(2,"Revendedora 2", 8699.5); 
        Revendedora cRev3 = new Revendedora(3,"Revendedora 3", 1000.0); 

        return Arrays.asList(new Object[][] {
            { 300.5, cRev1, 3333.0 },   
            { 500.0, cRev2, 8199.5 },   
            { 9999.0, cRev3, 1111.0 }  
        });
    }

    // 5. El Test real que se ejecutará 3 veces
    @Test
    public void testRetirarDinero() throws Exception {
        System.out.println("\nEjecutando test parametrizado...");
        System.out.println("Intentando retirar: $" + montoRetirar + " | Esperando saldo final de: $" + montoEsperado);
        
        revendedora.retirarDinero(montoRetirar);
        
        assertEquals(montoEsperado, revendedora.getSaldoCuenta(), 0.01);
    }
    
}
