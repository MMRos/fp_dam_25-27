import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class act1PreparedStatement {
    static String url = "jdbc:mysql://localhost:3306/empresaDB";
    static String user = "root";
    static String pass = "12345";

    public static void main(String[] args) {
        // Conectarse a la base de datos utilizando una URL JDBC válida. (try with
        // resources)
        try (Connection conn = DriverManager.getConnection(url, user, pass)) {

            // Insertar un cliente nuevo en la tabla CLIENTES.
            String sqlInsert = "insert into clientes (id_cliente, nombre, ciudad) values (?, ?, ?)";
            try (PreparedStatement psInsert = conn.prepareStatement(sqlInsert)) {
                psInsert.setInt(1, 5);
                psInsert.setString(2, "Rubén Hernández");
                psInsert.setString(3, "Madrid");
                psInsert.executeUpdate();
            }

            // Consultar todos los clientes e imprimirlos por consola recorriendo un
            // ResultSet
            String sqlSelect = "select * from clientes";
            try (PreparedStatement psSelect = conn.prepareStatement(sqlSelect);
                    ResultSet rs = psSelect.executeQuery()) {
                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id_cliente") +
                            ", nombre: " + rs.getString("nombre") +
                            ", ciudad: " + rs.getString("ciudad"));
                }
            }

            // Actualizar la ciudad de un cliente dado su id
            String sqlUpdate = "update clientes set ciudad = ? where id_cliente = ?";
            try (PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate)) {
                psUpdate.setString(1, "Bilbao");
                psUpdate.setInt(2, 5);
                psUpdate.executeUpdate();
            }

            // Eliminar un cliente por id.
            String sqlDelete = "delete from clientes where id_cliente = ?";
            try (PreparedStatement psDelete = conn.prepareStatement(sqlDelete)) {
                psDelete.setInt(1, 4);
                psDelete.executeUpdate();
            }

        } catch (SQLException e) {
            // Captura y muestra del error con SQLException.getMessage()
            System.err.println("Error SQL: " + e.getMessage());
        }
    }
}