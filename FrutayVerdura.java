import java.util.Date;

public class FrutayVerdura extends ProductoPerecedero{

    private String tipo;

    public FrutayVerdura(String nombre, float precio, String marca, int stock, String codigo, int peso, Date fechaCaducidad, String tipo) {
        super(nombre, precio, marca, stock, codigo, peso, fechaCaducidad);
        this.tipo = tipo;
    }

    public boolean aplicarDescuento(){
        return true;
    }
}