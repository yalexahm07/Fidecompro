
package fidecompro;
import java.util.ArrayList;

public class FideCompro {

    
    public static void main(String[] args) {
        
        Conexion.probarConexion();
        
        VentanaRegistrarUsuario ventana = new VentanaRegistrarUsuario();
        ventana.setVisible(true);
        
        Cliente cliente = new Cliente(1345, "Juan", "Carranza", "88540988", "juanca@gmail.com");
    
        Producto producto = new Producto(156, "Alimentos", "Arroz", "Arroz blanco", 1500, 20);
    
        Inventario inventario = new Inventario();
    
        inventario.agregarProducto(producto);
    
        System.out.println("INVENTARIO:");
        inventario.consultarInventario();
    
        Factura factura = new Factura(1, "12/11/2026", cliente);
    
        factura.crearFactura();
        factura.agregarProducto(producto, 1);
        factura.generarArchivo();
    }
    
}
