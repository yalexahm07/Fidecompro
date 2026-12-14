
package fidecompro;

import java.util.ArrayList;

public class Usuario extends Persona {
    
    private static ArrayList<Usuario> usuarios = new ArrayList<Usuario>();
    private int idUsuario;
    private String nombreUsuario;
    private String contraseña;
    
    public Usuario(int idUsuario, String nombre, String nombreUsuario, String contraseña) {
        super(nombre);
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.contraseña = contraseña;
    }
    public int getIdUsuario(){
        return idUsuario;
    }
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    public String getNombreUsuario(){
        return nombreUsuario;
    }
    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
    public String getContraseña(){
        return contraseña;
    }
    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    public void IniciarSesion(){
        System.out.println("Bienvenido " + nombreUsuario);
    }
    public void registrarUsuario(){
        usuarios.add(this);
        System.out.println("Usuario registrado correctamente.");
    }
    public static Usuario buscarUsuario(String nombreUsuario, String contraseña) {

    for (int i = 0; i < usuarios.size(); i++) {
        Usuario usuario = usuarios.get(i);

        if (usuario.getNombreUsuario().equals(nombreUsuario)) {
            if (usuario.getContraseña().equals(contraseña)) {
                return usuario;
            }
        }
    }
    return null;
    }
    public void cerrarSesion(){
        System.out.println("Sesion cerrada correctamente.");
    }
     @Override
    public void mostrarInformacion(){
        System.out.println("ID del usuario: " + idUsuario);
        System.out.println("Nombre: " + nombre);
        System.out.println("Nombre de usuario: " + nombreUsuario);
        
    }
    
    
}
