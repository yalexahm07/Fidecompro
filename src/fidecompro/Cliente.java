
package fidecompro;
import java.util.ArrayList;

public class Cliente extends Persona {
    private int idCliente;
    private String apellido;
    private String telefono;
    private String correo;
    
    private static ArrayList<Cliente> clientes = new ArrayList<Cliente>();
    
    public void registrarCliente() {
    clientes.add(this);
    System.out.println("Cliente registrado correctamente.");
}
    public static Cliente buscarCliente(int idCliente) {
    for (int i = 0; i < clientes.size(); i++) {
        Cliente cliente = clientes.get(i);

        if (cliente.getIdCliente() == idCliente) {
            return cliente;
        }
    }
    return null;
}

    public Cliente(int idCliente, String nombre, String apellido, String telefono, String correo) {
        super(nombre);
        this.idCliente = idCliente;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
    }
    public int getIdCliente(){
        return idCliente;
    }
    public void setIdCliente(int idCliente){
        this.idCliente = idCliente;
    }
    public String getApellido(){
        return apellido;
    }
    public void serApellido(String apellido){
        this.apellido = apellido;
    }
    public String getTelefono(){
        return telefono;
    }
    public void setTelefono(String telefono){
        this.telefono = telefono;
    }
    public String getCorreo(){
        return correo;
    }
    public void setCorreo(String correo){
        this.correo = correo;
    }
}
