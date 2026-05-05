import java.util.Date;

public abstract class Producto {

    //Un producto puede ser fisisco o digital. Los fisicos pueden ser perecederos o electronicos. Ademas puede haber servicios.

    private String nombre;
    private float precio;
    private String marca;
    private String codigo;

    public Producto(String nombre, float precio, String marca, String codigo) {
        this.nombre = nombre;
        this.precio = precio;
        this.marca = marca;
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public float getPrecio() {
        return precio;
    }

    public String getMarca() {
        return marca;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public abstract Boolean validarStock(int cantidadDeseada);

}