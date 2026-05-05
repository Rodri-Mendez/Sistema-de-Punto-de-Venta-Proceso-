public class ProductoDigital extends Producto{

    private String enlaceDescarga;

    public ProductoDigital(String nombre, float precio, String marca, String codigo, String enlaceDescarga) {
        super(nombre, precio, marca, codigo);
        this.enlaceDescarga = enlaceDescarga;
    }


    @Override
    public Boolean validarStock(int cantidadDeseada) {
        return true;
    }
}