package com.mycompany.smartocupation;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
public class GestorAlquileres {
    public DefaultTableModel buscarAlquileres(java.util.Date inicio, java.util.Date fin) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Ref. Vivienda");
        model.addColumn("Cliente");
        model.addColumn("Fecha Entrada");
        model.addColumn("Meses");
        model.addColumn("Precio/Mes");
        model.addColumn("Total");

        String sql = "SELECT v.referencia, c.nombre, a.fecha_entrada, a.meses_estimados, v.precio_mensual "
                + "FROM alquileres a "
                + "JOIN viviendas v ON a.id_vivienda = v.id "
                + "JOIN clientes c ON a.id_cliente = c.id "
                + "WHERE a.fecha_entrada BETWEEN ? AND ?";

        try (Connection conn = ConexionBD.conectar(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDate(1, new java.sql.Date(inicio.getTime()));
            pstmt.setDate(2, new java.sql.Date(fin.getTime()));

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Object[] fila = new Object[6];
                fila[0] = rs.getString("referencia");
                fila[1] = rs.getString("nombre");
                fila[2] = rs.getDate("fecha_entrada");
                int meses = rs.getInt("meses_estimados");
                double precio = rs.getDouble("precio_mensual");
                fila[3] = meses;
                fila[4] = precio;
                fila[5] = meses * precio;
                model.addRow(fila);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return model;
    }
}
