package igu;
import com.mycompany.smartocupation.GestorAlquileres;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.MessageFormat;

public class Pantalla extends javax.swing.JFrame {

    private calendario compCalendario; 
    private JTable tablaResultados;
    private JButton btnBuscar;
    private JButton btnInforme;
    private final GestorAlquileres gestor;

    public Pantalla() {
        gestor = new GestorAlquileres(); // inciamos logica 
        initComponents();
        
        // Configuración de la ventana
        this.setTitle(" Gestión de Alquileres");
        this.setSize(900, 600);
        this.setLocationRelativeTo(null); // 
        this.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
    }

    private void initComponents() {
        // Layout principal
        setLayout(new BorderLayout());

        //
        JPanel panelSuperior = new JPanel();
        panelSuperior.setLayout(new BoxLayout(panelSuperior, BoxLayout.Y_AXIS));
        
        JLabel titulo = new JLabel("Histórico de Alquileres");
        titulo.setFont(new Font("Segoe UI Black", Font.BOLD, 24));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Espaciado visual
        panelSuperior.add(Box.createVerticalStrut(20));
        panelSuperior.add(titulo);
        panelSuperior.add(Box.createVerticalStrut(20));

        JPanel panelFiltros = new JPanel();
        // Instanciamos el componente calendario
        compCalendario = new calendario(); 
        btnBuscar = new JButton("Buscar Alquileres");
        
        panelFiltros.add(compCalendario);
        panelFiltros.add(btnBuscar);
        
        panelSuperior.add(panelFiltros);
        panelSuperior.add(Box.createVerticalStrut(10));

        add(panelSuperior, BorderLayout.NORTH);

        // Panel Central de la tabla
        tablaResultados = new JTable();
        JScrollPane scrollPane = new JScrollPane(tablaResultados);
        add(scrollPane, BorderLayout.CENTER);

        //  Panel Inferior de la tabla
        JPanel panelInferior = new JPanel();
        btnInforme = new JButton("Generar Informe");
        panelInferior.add(btnInforme);
        add(panelInferior, BorderLayout.SOUTH);

        
        
        // Acción del botón Buscar
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (compCalendario.getFechaInicio() == null || compCalendario.getFechaFin() == null) {
                    JOptionPane.showMessageDialog(Pantalla.this, "Por favor seleccione ambas fechas en el calendario.");
                    return;
                }
                // Se llama  a la base de datos
                try {
                    tablaResultados.setModel(gestor.buscarAlquileres(
                            compCalendario.getFechaInicio(), 
                            compCalendario.getFechaFin()
                    ));
                } catch (Exception ex) {
                     JOptionPane.showMessageDialog(Pantalla.this, "Error base de datos: " + ex.getMessage());
                }
            }
        });

        // Acción del botón Informe
        btnInforme.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Se genera un informe estilo impresión
                    MessageFormat header = new MessageFormat("Informe de Alquileres - SmartOcupation");
                    MessageFormat footer = new MessageFormat("Página {0,number,integer}");
                    boolean complete = tablaResultados.print(JTable.PrintMode.FIT_WIDTH, header, footer);
                    if (complete) {
                        JOptionPane.showMessageDialog(Pantalla.this, "Informe generado correctamente.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(Pantalla.this, "Error al generar informe: " + ex.getMessage());
                }
            }
        });
    }
}
