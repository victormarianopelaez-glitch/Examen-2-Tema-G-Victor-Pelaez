/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Pelaez_Victor_TemaG;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;

/**
 *
 * @author Victor
 */
public class RevendedoraTest {
    
    static int i = 1; 
      
    Revendedora revCuenta;
    Revendedora rev3;
    
    public RevendedoraTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
        LocalDate fechaLocal = LocalDate.of(2024, Month.JUNE, 8);
        System.out.println("Fecha de transacción y la fechaLocal -> " + fechaLocal.getYear() + ", " + fechaLocal.getMonth() + ", " + fechaLocal.getDayOfMonth());
    }
    
    @AfterClass
    public static void tearDownClass() {
        System.out.println("FIN de la transacción");
    }
    
    @Before
    public void setUp() {
        revCuenta = new Revendedora(1,"Origen", 50000.0); 
        rev3 = new Revendedora(2,"Auxiliar", 10000.0);       
    }
    
    @After
    public void tearDown() {
        System.out.println("Transaccion " + i + " > El monto en cuenta es " + revCuenta.getSaldoCuenta());
        i++; 
    }

  
    @Test(expected = Exception.class)
    public void testRetirarFallo() throws Exception {
        System.out.println("\nEjecutando testRetirarFallo...");
        revCuenta.retirarDinero(88000.0); 
    }
    
    @Test
    public void testRetirarExito() throws Exception {
        System.out.println("\nEjecutando testRetirarExito...");
        revCuenta.retirarDinero(15000.0); 
       
        assertEquals(35000.0, revCuenta.getSaldoCuenta(), 0.0);
    }
    
   @Test
    public void testDepositarDinero() {
        System.out.println("\nEjecutando testDepositarDinero...");

        revCuenta = new Revendedora(3,"Origen", 9000.0);
        Revendedora cuentaInexistente = null;
        assertNull("La cuenta auxiliar debe ser nula", cuentaInexistente);
        
        revCuenta.depositarDinero(2000.0);
        
        assertEquals(11000.0, revCuenta.getSaldoCuenta(), 0.2);
    }

    @Test
    public void testTransferirCuentaNoNula() throws Exception {
        System.out.println("\nEjecutando testTransferirCuentaNoNula...");
        
        Revendedora rev2 = new Revendedora(4,"Revendedora Auxiliar 2", 5000.0);
        assertNotNull("Verificamos que revCuenta NO sea nula", revCuenta);
        Revendedora cuentaNula = null;
        assertNull("Validación extra nula", cuentaNula);
        revCuenta.transferirDinero(rev2, 1000.0);
    }

    @Test
    public void testSiempreFalla() {
        System.out.println("\nEjecutando testSiempreFalla...");
        

        fail("Este test falla a propósito por requerimiento del profesor.");
    }
   @Test
    public void testDolarMEP1() {
        System.out.println("\nEjecutando testDolarMEP1...");
        double resultado = revCuenta.convertirMoneda("1300");
        assertEquals(1300.0, resultado, 0.0);
    }

    @Test
    public void testDolarMEP2() {
        System.out.println("\nEjecutando testDolarMEP2...");

        revCuenta.convertirMoneda("1300 U$S");
    }

    @Test
    public void testMismaRevendedora() {
        System.out.println("\nEjecutando testMismaRevendedora...");
        assertSame("Las cuentas son diferentes---", revCuenta, rev3);
    }

    @Test(timeout = 60)
    public void testPagoDemorado() throws InterruptedException {
        System.out.println("\nEjecutando testPagoDemorado...");
        revCuenta.pagoDemorado();
    }
}
