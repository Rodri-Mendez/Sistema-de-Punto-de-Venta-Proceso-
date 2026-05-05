public class EncargadoInventario extends Usuario{

    public EncargadoInventario(String nomUsuario, String contaseña, String Turno){
        super(nomUsuario, contaseña, Turno);
    }

    public void comprar(){
        System.out.println("Encargado de inventario " + nomUsuario+ " comprando...");
    }
}