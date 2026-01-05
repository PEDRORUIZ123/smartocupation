package com.mycompany.smartocupation;
import java.time.LocalDate;
import javax.swing.table.DefaultTableModel;
import org.junit.Test;
import static org.junit.Assert.*; // Usamos Assert de JUnit 4 (el clásico)

public class Testing {
    
    @Test
    public void testBuscarAlquileres() {
        System.out.println("Prueba Unitaria: Buscar Alquileres");
        
        GestorAlquileres instance = new GestorAlquileres();
       
        LocalDate inicioLocal = LocalDate.of(2023, 1, 1);
        LocalDate finLocal = LocalDate.of(2025, 12, 31);
       
        java.sql.Date fechaInicio = java.sql.Date.valueOf(inicioLocal);
        java.sql.Date fechaFin = java.sql.Date.valueOf(finLocal);
        
        DefaultTableModel result = instance.buscarAlquileres(fechaInicio, fechaFin);
        
        assertNotNull("El modelo de la tabla no debe ser nulo", result);
        assertEquals("Debe tener 6 columnas", 6, result.getColumnCount());
        System.out.println(" Se encontro tanto numero de datos : " + result.getRowCount());
    }
}