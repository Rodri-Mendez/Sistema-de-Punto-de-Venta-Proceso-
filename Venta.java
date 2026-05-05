import java.util.Date;

public class Venta {
    private Date fecha;
    private float total;
    private String vendedor;

    public Date getFecha() {
        return fecha;
    }

    public float getTotal() {
        return total;
    }

    public String getVendedor() {
        return vendedor;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public void setVendedor(String vendedor) {
        this.vendedor = vendedor;
    }

    public float calcularToal(DetalleVenta subtotal, float porcentajeImpuestos){
        float sub = subtotal.getSubtotal();
        this.total = (sub + (sub * porcentajeImpuestos));
        return this.total;
    }
}