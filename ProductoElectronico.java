public class ProductoElectronico extends ProductoFisico{

    private int mesesGarantia;

    public ProductoElectronico(String nombre, float precio, String marca, int stock, String codigo, int peso, int mesesGarantia) {
        super(nombre, precio, marca, stock, codigo, peso);
        this.mesesGarantia = mesesGarantia;
    }
}