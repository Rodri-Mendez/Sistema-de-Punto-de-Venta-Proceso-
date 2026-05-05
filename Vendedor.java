public class Vendedor extends Usuario {

    public Vendedor(String nomUsuario, String contraseña, String Turno){
        super(nomUsuario, contraseña, Turno);
    }

    public void vender(){
        System.out.println("Vendedor " + nomUsuario+ " vendiendo...");
    }

    public void aplicarDescuento(Venta ventaActual){
        float totalTemporal = ventaActual.getTotal();

        if(totalTemporal >1000.00){
            float descuento = totalTemporal * 0.10f;
            float nuevoTotal = totalTemporal - descuento;
            ventaActual.setTotal(nuevoTotal);
            System.out.println("Descuento del 10% autorizado y aplicado");
        }else{
            System.out.println("La venta no alcanza el omto minimo para descuento");
        }
    }
}