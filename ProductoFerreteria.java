public abstract class ProductoFerreteria extends ProductoFisico implements IPesable {

    public ProductoFerreteria(String nombre, float precio, String marca, int stock, String codigo, int peso) {
        super(nombre, precio, marca, stock, codigo, peso);
    }
}