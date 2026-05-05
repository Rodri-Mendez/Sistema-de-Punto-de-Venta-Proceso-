public class Usuario {
    protected String nomUsuario;
    protected String turno;
    protected String contraseña;


    public Usuario(String nomUsuario, String turno, String contraseña){
        this.nomUsuario = nomUsuario;
        this.contraseña = contraseña;
        this.turno = turno;
    }

    public void setContraseña(String nuevaContraseña){
        contraseña = nuevaContraseña;
    }

    public void setTurno(String nuevoTurno){
        turno = nuevoTurno;
    }

    public String getNomUsuario(){
        return  nomUsuario;
    }

    public String getContraseña(){
        return  contraseña;
    }

    public String getTurno(){
        return turno;
    }
}