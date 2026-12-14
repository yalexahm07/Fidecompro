
package fidecompro;

import java.util.ArrayList;

public class Inventario {
    private ArrayList<Producto> productos;
    
    public Inventario(){
        productos = new ArrayList<Producto>();
    }
    public void agregarProducto(Producto producto){
        productos.add(producto);
        System.out.println("Producto agregado al inventario.");
    }
    public void actualizarCantidad(int idProducto, int nuevaCantidad){
        for (Producto producto : productos) {
            if (producto.getIdProducto() == idProducto) {
                producto.setCantidad(nuevaCantidad);
                System.out.println("Cantidad actualizada correctamente.");
                return;
    }
       } 
        System.out.println("Producto no encontrado.");
}
    public void consultarInventario(){
        for (Producto producto : productos) {
            producto.consultarProducto();
            System.out.println();
    }
    }
   }
    
