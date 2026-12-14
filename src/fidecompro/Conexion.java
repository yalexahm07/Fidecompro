
package fidecompro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    public static Connection conectar() {
    Connection conexion = null;

    try {
        conexion = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/Fidecompro",
            "root",
            "yale123"
        );

        System.out.println("Conexión exitosa");

    } catch (SQLException e) {
        System.out.println("Error de conexión: " + e.getMessage());
    }

    return conexion;
}
    public static void probarConexion() {
    Connection conexion = conectar();

    if (conexion != null) {
        System.out.println("La base de datos está conectada.");
    }
}
}
