import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class VentanaSimulacion extends JFrame {
    private JTable tabla;
    private DefaultTableModel modelo;
    private JButton btnIniciar;
    private JTextArea areaReporte; 

    public VentanaSimulacion() {
        setTitle("Simulación de Cobro - IUDigital");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Botón superior
        btnIniciar = new JButton("Iniciar Simulación");
        add(btnIniciar, BorderLayout.NORTH);

        // Tabla central
        String[] columnas = {"Cajera", "Cliente", "Producto", "Tiempo", "Costo"};
        modelo = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        
        areaReporte = new JTextArea(8, 20);
        areaReporte.setEditable(false);
        areaReporte.setBackground(new Color(240, 240, 240));
        add(new JScrollPane(areaReporte), BorderLayout.SOUTH);

        btnIniciar.addActionListener(e -> ejecutarSimulacion());
    }

    private void ejecutarSimulacion() {
        modelo.setRowCount(0);
        areaReporte.setText(""); 

        // Datos Cliente 1
        List<Producto> lista1 = new ArrayList<>();
        lista1.add(new Producto("Leche", 3500, 1000));
        lista1.add(new Producto("Arroz", 5000, 2000));
        Cliente c1 = new Cliente("Duvian", lista1);

        // Datos Cliente 2
        List<Producto> lista2 = new ArrayList<>();
        lista2.add(new Producto("Café", 12000, 1500));
        lista2.add(new Producto("Pan", 2000, 500));
        Cliente c2 = new Cliente("Marta", lista2);

        long tiempoIni = System.currentTimeMillis();

       
        Cajera cajera1 = new Cajera("Cajera 1", c1, tiempoIni, modelo, areaReporte);
        Cajera cajera2 = new Cajera("Cajera 2", c2, tiempoIni, modelo, areaReporte);

        cajera1.start();
        cajera2.start();
    }
}