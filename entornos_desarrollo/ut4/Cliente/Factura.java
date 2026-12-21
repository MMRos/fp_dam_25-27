package Cliente;

class Factura {
    public static void imprimirFactura(Cliente cliente) {
        System.out.println("Factura para: " + cliente.getNombreCliente());
        System.out.println("Precio unitario: " + cliente.getPrecioUnitario());
        System.out.println("Cantidad de articulos: " + cliente.getCantidadArticulos());
        System.out.println("Subtotal: " + cliente.calcularSubTotal());
        System.out.println("Total: " + cliente.calcularTotal());
    }

    /**
     * Crea un cliente y muestra su factura.
     * 
     * @see Cliente#Cliente(String, double, int)
     */
    public static void main(String[] args) {
        Cliente clienteJuan = new Cliente("Juan", 15.0, 12);
        imprimirFactura(clienteJuan);
    }
}
