import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "JAVA";
        String pass= "12345";
        try (Connection conn = DriverManager.getConnection(url, user, pass))
        {
            Statement stmt = conn.createStatement();

            try {
                try {
                    stmt.executeUpdate("DROP TABLE EMPLEADO");
                    System.out.println("Tabla EMPLEADO eliminada");
                } catch (SQLException e) {
                    if (e.getErrorCode() == 942) { // ORA-00942: table does not exist
                        System.out.println("La tabla EMPLEADO no existía");
                    } else {
                        throw e;
                    }
                }

                try {
                    stmt.executeUpdate("DROP TABLE DEPARTAMENTO");
                    System.out.println("Tabla DEPARTAMENTO eliminada");
                } catch (SQLException e) {
                    if (e.getErrorCode() == 942) { // ORA-00942: table does not exist
                        System.out.println("La tabla DEPARTAMENTO no existía");
                    } else {
                        throw e;
                    }
                }
            } catch (SQLException e) {
                System.out.println("Error al eliminar tablas: " + e.getMessage());
                e.printStackTrace();
            }

            String query = "CREATE TABLE departamento (" +
                    "id NUMBER PRIMARY KEY," +
                    "nombre VARCHAR2(100))";
            stmt.execute(query);

            String query2 = "CREATE TABLE empleado (" +
                    "id NUMBER PRIMARY KEY," +
                    "nombre VARCHAR2(100)," +
                    "salario NUMBER(10, 2)," +
                    "departamento_id NUMBER," +
                    "FOREIGN KEY (departamento_id) REFERENCES departamento(id))";
            stmt.execute(query2);

            System.out.println("Tablas departamento, empleado creadas");
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
            e.printStackTrace();
        }

    }
}