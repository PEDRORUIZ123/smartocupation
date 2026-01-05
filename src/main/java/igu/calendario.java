package igu;
import com.toedter.calendar.JDateChooser;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.FlowLayout;
import java.util.Date;

public class calendario extends JPanel {
    private JDateChooser fechaInicio;
    private JDateChooser fechaFin;

    public calendario() {
        initComponents();
    }
    private void initComponents() {
        this.setLayout(new FlowLayout());
        
        JLabel lblDe = new JLabel("Desde:");
        fechaInicio = new JDateChooser();
        fechaInicio.setDateFormatString("yyyy-MM-dd");
        
        JLabel lblHasta = new JLabel("Hasta:");
        fechaFin = new JDateChooser();
        fechaFin.setDateFormatString("yyyy-MM-dd");
        this.add(lblDe);
        this.add(fechaInicio);
        this.add(lblHasta);
        this.add(fechaFin);
    }
    public Date getFechaInicio() {
        return fechaInicio.getDate();
    }
    public Date getFechaFin() {
        return fechaFin.getDate();
    }
}