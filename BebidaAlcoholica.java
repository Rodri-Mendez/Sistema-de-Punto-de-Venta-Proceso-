public class BebidaAlcoholica extends ProductoFisico implements IRestringible{


    public BebidaAlcoholica(String nombre, float precio, String marca, int stock, String codigo, int peso) {
        super(nombre, precio, marca, stock, codigo, peso);
    }

    @Override
    public boolean validarEdad(int edad) {
        if (edad >= edadminima)
            return true;
        else
            return false;
        // return edad>= edadminima;
    }
}
