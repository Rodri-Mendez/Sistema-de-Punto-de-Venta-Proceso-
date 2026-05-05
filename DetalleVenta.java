public class DetalleVenta {
    private Producto producto;
    private int cantidad;
    private float precioUnitario;
    private float subtotal;
    private float impuestos;

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public float getPrecioUnitario() {
        return precioUnitario;
    }

    public float getSubtotal() {
        return subtotal;
    }

    public float getImpuestos() {
        return impuestos;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecioUnitario(float precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public void setSubtotal(float subtotal) {
        this.subtotal = subtotal;
    }

    public void setImpuestos(float impuestos) {
        this.impuestos = impuestos;
    }
}