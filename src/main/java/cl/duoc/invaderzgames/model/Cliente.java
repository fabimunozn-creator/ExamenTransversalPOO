package cl.duoc.invaderzgames.model;

public class Cliente {
    private String RUT;
    private String nombreCompleto;
    private String telefono;
    private String correo;
    private int numRentas;

    public Cliente(){

    }

    public Cliente(String RUT, String nombreCompleto, String telefono, String correo, int numRentas) {
        setRUT(RUT);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        setCorreo(correo);
    }

    public String getRUT() {
        return RUT;
    }

    public void setRUT(String RUT) {
        
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto.trim().isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar en blanco");
        }
        this.nombreCompleto = nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getNumRentas() {
        return numRentas;
    }

    public void setNumRentas(int numRentas) {
        this.numRentas = numRentas;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "RUT='" + RUT + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correo='" + correo + '\'' +
                ", numRentas=" + numRentas +
                '}';
    }
}
