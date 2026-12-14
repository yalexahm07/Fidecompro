 
package fidecompro;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Factura {
    private int numeroFactura;
    private String fecha;
    private Cliente cliente;
    private ArrayList<Producto> productos;
    private ArrayList<Integer> cantidades;
    private double total;
    private String archivoFactura;
    
    public Factura(int numeroFactura, String fecha, Cliente cliente){
        this.numeroFactura = numeroFactura;
        this.fecha = fecha;
        this.cliente = cliente;
        this.productos = new ArrayList<Producto>();
        this.cantidades = new ArrayList<Integer>();
        this.total = 0;
    }
    public int getNumeroFactura() {
        return numeroFactura;
    }
    public String getFecha() {
        return fecha;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public ArrayList<Producto> getProductos() {
        return productos;
    }
    public ArrayList<Integer> getCantidades() {
        return cantidades;
    }
    public void crearFactura(){
        System.out.println("Factura creada correctamente.");
    }
    public void agregarProducto(Producto producto, int cantidad){
        productos.add(producto);
        cantidades.add(cantidad);
        calcularTotal();
    }
    private void calcularTotal() {
        total = 0;
        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            int cantidad = cantidades.get(i);

            total += producto.getPrecio() * cantidad;
            }
    }
    public double getTotal() {
        return total;
    }
    public void guardarEnBaseDatos() {
        String sql = "INSERT INTO Facturas (numeroFactura, fecha, idCliente, total) VALUES (?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
                PreparedStatement consulta = conexion.prepareStatement(sql)) {
            
            consulta.setInt(1, numeroFactura);
            consulta.setString(2, fecha);
            consulta.setInt(3, cliente.getIdCliente());
            consulta.setDouble(4, total);

            consulta.executeUpdate();

            System.out.println("Factura guardada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al guardar la factura: " + e.getMessage());
    }
}
    public void guardarDetallesEnBaseDatos() {
        String sql = "INSERT INTO DetallesFactura (numeroFactura, idProducto, cantidad, precio) VALUES (?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
                PreparedStatement consulta = conexion.prepareStatement(sql)) {
            for (int i = 0; i < productos.size(); i++) {
                Producto producto = productos.get(i);
                int cantidad = cantidades.get(i);

                consulta.setInt(1, numeroFactura);
                consulta.setInt(2, producto.getIdProducto());
                consulta.setInt(3, cantidad);
                consulta.setDouble(4, producto.getPrecio());

                consulta.executeUpdate();
        }
            System.out.println("Detalles de la factura guardados correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al guardar los detalles: " + e.getMessage());
    }
}
    public void generarArchivo(){
        archivoFactura = "Factura-" + numeroFactura + ".txt";
        
        try {
            PrintWriter archivo = new PrintWriter(
            new FileWriter(archivoFactura));
            
            archivo.println("FACTURA FIDECOMPRO");
            archivo.println("Numero de factura: " + numeroFactura);
            archivo.println("Fecha: " + fecha);
            archivo.println("Cliente: " + cliente.getNombre());
            archivo.println("PRODUCTOS:");
            
            for (int i = 0; i < productos.size(); i++) {
                Producto producto = productos.get(i);
                int cantidad = cantidades.get(i);
                double subtotal = producto.getPrecio() * cantidad;

                archivo.println("Producto: " + producto.getNombre());
                archivo.println("Cantidad: " + cantidad);
                archivo.println("Precio: " + producto.getPrecio());
                archivo.println("Subtotal: " + subtotal);
}
            
            archivo.println("TOTAL: " + total);
            
            archivo.close();
            
            System.out.println("Factura generada correctamente");
        }catch (IOException e){
            System.out.println("Error al generar la factura: " + e.getMessage());
        }
        
    }
    
}
