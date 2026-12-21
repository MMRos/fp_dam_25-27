package Cliente;

public class Cliente {

    private String nombreCliente;
    private double precioUnitario;
    private int cantidadArticulos;

    public Cliente(String nombreCliente, double precioUnitario, int cantidadArticulos) {
        this.nombreCliente = nombreCliente;
        this.precioUnitario = precioUnitario;
        this.cantidadArticulos = cantidadArticulos;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getCantidadArticulos() {
        return cantidadArticulos;
    }

    public void setCantidadArticulos(int cantidadArticulos) {
        this.cantidadArticulos = cantidadArticulos;
    }

    /**
     * Calcula el subtotal de la factura.
     * 
     * @return El subtotal de la factura.
     */
    public double calcularSubTotal() {
        return precioUnitario * cantidadArticulos;
    }

    /**
     * Calcula el total de la factura.
     * 
     * @return El total de la factura o su subtotal si no hay descuento.
     */
    public double calcularTotal() {
        if (cantidadArticulos > 10) {
            return calcularSubTotal() * 0.9;
        }
        return calcularSubTotal();
    }
}
