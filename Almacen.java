public class Almacen {

    private Producto[] inventario;
    private int indiceActual = 0;


    public Almacen(){
        inventario = new Producto[100];
    }

    public boolean agregarProducto(Producto p){
        if (indiceActual<100){
            inventario[indiceActual]= p;
            indiceActual++;
            return true;
        }else {
            return false;
        }
    }

    public void eliminarProducto(String codigo){
        for (int i = 0; i<indiceActual; i++){
            if(codigo.equals(inventario[i].getCodigo()));

            for(int j = i; j<indiceActual - 1; j++){
                inventario[j] = inventario[j+1];
            }
            indiceActual-=1;
            inventario[indiceActual]=null;
            break;
        }
    }

    public String toString(){

        StringBuilder imprimir = new StringBuilder();
        for(int i = 0; i < indiceActual; i++){
            imprimir.append(inventario[i].getNombre()).append("");
        }
        return imprimir.toString();
    }
}