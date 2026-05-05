import java.util.Date;

public class ProductoPerecedero extends ProductoFisico{

    private Date fechaCaducidad;

    public ProductoPerecedero(String nombre, float precio, String marca, int stock, String codigo, int peso, Date fechaCaducidad) {
        super(nombre, precio, marca, stock, codigo, peso);
        this.fechaCaducidad = fechaCaducidad;
    }
}