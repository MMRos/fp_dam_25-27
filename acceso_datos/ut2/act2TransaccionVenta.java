import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class act2TransaccionVenta {
    private static final String url = "jdbc:mysql://localhost:3306/tiendaDB";
    private static final String user = "root";
    private static final String pass = "12345";

    public static void main(String[] args) {
        String sqlVenta = "insert into ventas (id_venta, id_producto, unidades, fecha) values (?, ?, ?, ?)";
        String sqlStock = "update productos set stock = stock - ? where id_producto = ?";

        // Conectarse a la base de datos utilizando una URL JDBC válida. (try with
        // resources)
        try (Connection conn = DriverManager.getConnection(url, user, pass)) {

            // Desactivar el auto-commit para control manual
            conn.setAutoCommit(false);

            // Insertar un registro en la tabla VENTAS y
            // Restar del stock del producto las unidades vendidas (única transacción)
            try (PreparedStatement psVenta = conn.prepareStatement(sqlVenta);
                    PreparedStatement psStock = conn.prepareStatement(sqlStock)) {

                // Datos de la venta
                psVenta.setInt(1, 501);
                psVenta.setInt(2, 1); // id_producto
                psVenta.setInt(3, 1); // unidades vendidas
                psVenta.setDate(4, new java.sql.Date(System.currentTimeMillis()));
                psVenta.executeUpdate();

                // Actualizar stock
                psStock.setInt(1, 1); // unidades a restar
                psStock.setInt(2, 1); // id_producto
                psStock.executeUpdate();

                // Si ambas instrucciones son correctas → hacer commit()
                conn.commit();
                System.out.println("Transacción completada.");

                // Si ocurre un error (por ejemplo, unidades negativas o id inexistente) → hacer
                // rollback()
            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Transacción revertida. Motivo: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.err.println("Error de conexión: " + e.getMessage());
        }
    }
}