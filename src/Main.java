// Importes necesarios para el programa (específicos para evitar ambigüedades)
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

// Clase Main para la ejecucion del programa
public class Main {
    public static void main(String[] args) {
        // Datos para conectarse a la base de datos
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "JAVA";
        String pass = "12345";

        // Try-catch con recursos para la conexión (solo la Connection)
        try (Connection conn = DriverManager.getConnection(url, user, pass))
        {
            // Crear Statement para ejecutar comandos SQL
            Statement stmt = conn.createStatement();

            // Bloque try-catch anidado para manejar la eliminación de tablas
            try {
                // Intentar eliminar la tabla EMPLEADO (primero por la FK)
                try {
                    stmt.executeUpdate("DROP TABLE EMPLEADO");
                    System.out.println("Tabla EMPLEADO eliminada");
                } catch (SQLException e) {
                    // ORA-00942: la tabla no existe (código 942)
                    if (e.getErrorCode() == 942) {
                        System.out.println("La tabla EMPLEADO no existía");
                    } else {
                        // Si es otro error, lo relanzamos
                        throw e;
                    }
                }

                // Intentar eliminar la tabla DEPARTAMENTO
                try {
                    stmt.executeUpdate("DROP TABLE DEPARTAMENTO");
                    System.out.println("Tabla DEPARTAMENTO eliminada");
                } catch (SQLException e) {
                    // ORA-00942: la tabla no existe (código 942)
                    if (e.getErrorCode() == 942) {
                        System.out.println("La tabla DEPARTAMENTO no existía");
                    } else {
                        // Si es otro error, lo relanzamos
                        throw e;
                    }
                }
            } catch (SQLException e) {
                // Capturar cualquier error relanzado durante la eliminación
                System.out.println("Error al eliminar tablas: " + e.getMessage());
                e.printStackTrace();
            }

            // Crear la tabla DEPARTAMENTO (primero por la PK)
            String query = "CREATE TABLE departamento (" +
                    "id NUMBER PRIMARY KEY," +
                    "nombre VARCHAR2(100))";
            stmt.execute(query);

            // Crear la tabla EMPLEADO con clave foránea a DEPARTAMENTO
            String query2 = "CREATE TABLE empleado (" +
                    "id NUMBER PRIMARY KEY," +
                    "nombre VARCHAR2(100)," +
                    "salario NUMBER(10, 2)," +
                    "departamento_id NUMBER," +
                    "FOREIGN KEY (departamento_id) REFERENCES departamento(id))";
            stmt.execute(query2);

            System.out.println("Tablas departamento, empleado creadas");

        } catch (SQLException e) {
            // Capturar y mostrar cualquier error de conexión
            System.out.println("Error de conexión: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
