import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Cajera extends Thread {
    private String nombre;
    private Cliente cliente;
    private long initialTime;
    private DefaultTableModel modeloTabla; 
    private JTextArea areaReporte;

    public Cajera(String nombre, Cliente cliente, long initialTime, DefaultTableModel modeloTabla, JTextArea areaReporte) {
        this.nombre = nombre;
        this.cliente = cliente;
        this.initialTime = initialTime;
        this.modeloTabla = modeloTabla;
        this.areaReporte = areaReporte;
    }

    @Override
    public void run() {
        double totalCompra = 0;
        for (Producto producto : cliente.getCarrito()) {
            this.esperarXsegundos(producto.getTiempoProcesamiento());
            totalCompra += producto.getPrecio();

            modeloTabla.addRow(new Object[]{
                this.nombre, 
                cliente.getNombre(), 
                producto.getNombre(), 
                producto.getTiempoProcesamiento() + "ms", 
                "$" + producto.getPrecio()
            });
        }
        
        long tiempoFinal = (System.currentTimeMillis() - initialTime) / 1000;
        
        
        areaReporte.append(">>> FINALIZADO: " + nombre + " | Cliente: " + cliente.getNombre() + 
                          " | Total Cobrado: $" + totalCompra + " | Tiempo: " + tiempoFinal + " seg\n");
    }

    private void esperarXsegundos(int milisegundos) {
        try { Thread.sleep(milisegundos); } catch (InterruptedException ex) { Thread.currentThread().interrupt(); }
    }
}