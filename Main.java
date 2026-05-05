import java.util.Date;

public class Main{
    public static void main(String[] args){
        Usuario vendedor1 = new Vendedor("Jose", "picafresashot", "Matutino");
        ((Vendedor)vendedor1).vender();// Esto se llama casting. Existen 2 down(abojo) y up(arriba el compilador se encarga yo no hago nada)
        Usuario aña1 = new EncargadoInventario("Momichi", "Causa123", "Vespertino");
        ((EncargadoInventario)aña1).comprar();
        Usuario admin1 = new Administrador("Ward", "calicapan2", "Matutino");
        Usuario usuario1 = new EncargadoInventario("Good", "Vespertino", "frefiyer");
        ((EncargadoInventario)usuario1).comprar();//downcasting

        Producto miLibro = new ProductoDigital("Ebook Java", 250.0f, "Oracle", "DIG-001",  "http://descarga.com/java");

        Producto miLeche = new ProductoPerecedero("Leche Condensada", 25.0f, "La La", 26, "PER-001", 3, new Date(12/01/2028));

        System.out.println("¿Hay Stock del Libro Digital? " + miLibro.validarStock(1000));

        System.out.println("¿Hay Stock de la Leche? " + miLeche.validarStock(100));

        Almacen a = new Almacen();

        Producto p = new FrutayVerdura("Melon", 10.0f, "Pato", 3, "1111", 200, , "Fisico");
    }
}