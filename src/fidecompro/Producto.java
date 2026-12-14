
package fidecompro;

import java.util.ArrayList;


public class Producto {
    private int idProducto;
    private String tipoProducto;
    private String nombre;
    private String descripcion;
    private double precio;
    private int cantidad;
    
    private static ArrayList<Producto> productos = new ArrayList<Producto>();
    
    public Producto(int idProducto, String tipoProducto, String nombre, String descripcion, double precio, int cantidad){
        this.idProducto = idProducto;
        this.tipoProducto = tipoProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.cantidad = cantidad;
    }
    public int getIdProducto(){
        return idProducto;
    }
    public void setIdProducto(int idProducto){
        this.idProducto = idProducto;
    }
    public String gettipoProducto(){
        return tipoProducto;
    }
    public void setTipoProducto(String tipoProducto){
        this.tipoProducto = tipoProducto;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getDescripcion(){
        return descripcion;
    }
    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }
    public double getPrecio(){
        return precio;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }
    public int getCantidad(){
        return cantidad;
    }
    public void setCantidad(int cantidad){
        this.cantidad = cantidad;
    }
    public void registrarProducto(){
        productos.add(this);
        System.out.println("Producto registrado correctamente.");
    }
    public static Producto buscarProducto(int idProducto) {
    for (int i = 0; i < productos.size(); i++) {
        Producto producto = productos.get(i);

        if (producto.getIdProducto() == idProducto) {
            return producto;
        }
    }
    return null;
}
    public static ArrayList<Producto> obtenerProductos() {
    return productos;
}
    public void actualizarProducto(String nombre, String descripcion, double precio){
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }
    public void consultarProducto(){
        System.out.println("Producto " + nombre);
        System.out.println("Tipo " + tipoProducto);
        System.out.println("Descripción " + descripcion);
        System.out.println("Precio " + precio);
        System.out.println("Cantidad " + cantidad);
    }
    public void actualizarInventario(int nuevaCantidad){
        this.cantidad = nuevaCantidad;
        
    }
   
}
