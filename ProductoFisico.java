public abstract class ProductoFisico extends Producto{

    private int stock;
    private float peso;

    public ProductoFisico(String nombre, float precio, String marca, int stock, String codigo, int peso) {
        super(nombre, precio, marca,codigo);
        this.stock = stock;
        this.peso = peso;
    }

    @Override
    public Boolean validarStock(int cantidadDeseada) {
        if (cantidadDeseada<= stock){
            return true;
        }else{
            return false;
        }
    }
}