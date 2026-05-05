public class Administrador extends Usuario{

    public Administrador(String nomUsuario, String contraseña, String Turno){
        super(nomUsuario, contraseña, Turno);
    }
    public void agregarProducto(){
        System.out.println("Administrador " + nomUsuario + " agregando productos...");
    }

    public void modificarProducto(){
        System.out.println("Administrador modificando productos");
    }

    public void eliminarProducto(){
        System.out.println("Administrador eliminado productos");
    }
}