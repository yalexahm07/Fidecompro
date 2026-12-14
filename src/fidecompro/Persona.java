
package fidecompro;


public class Persona {
    protected String nombre;
    
    public Persona(String nombre){
        this.nombre = nombre;
    }
    public String getNombre(){
        return nombre;
    }
    public void serNombre(String nombre){
        this.nombre = nombre;
    }
    public void mostrarInformacion(){
        System.out.println("Nombre: " + nombre);
    }
    
}
