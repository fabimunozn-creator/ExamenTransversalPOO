package cl.duoc.invaderzgames.model;

public class Cliente {
    private String rut;
    private String nombreCompleto;
    private String telefono;
    private String correo;
    private int numRentas;

    public Cliente(){

    }

    public Cliente(String rut, String nombreCompleto, String telefono, String correo, int numRentas) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        setCorreo(correo);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut.length() != 9){
            throw new IllegalArgumentException("El rut debe tener sí o sí 9 dígitos");
        }
        boolean noTieneSoloNumeros = true;
        //A continuación viene un código que fue sacado de https://medium.com/@AlexanderObregon/checking-if-text-contains-only-numbers-in-java-0cbca63ba3bc
        for (int i = 0; i < rut.length()-1-1; i++){
            if (Character.isDigit(rut.charAt(i))) { //Se comprueba que el caracter dentro del rut sea un dígito, con los 8 primeros caracteres
                noTieneSoloNumeros = false;
            }
        }
        if (noTieneSoloNumeros){
            throw new IllegalArgumentException("Los 8 primeros dígitos no puede ser letras");
        }
        char ultimoNumero = rut.charAt(8);
        if (!Character.isDigit(ultimoNumero)
        || !(ultimoNumero == 'k' || ultimoNumero == 'K')){
            throw new IllegalArgumentException("El último dígito debe ser un dígito o una k");
        }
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
        if (telefono.length() != 9){
            throw new IllegalArgumentException("El telefono debe tener 9 dígitos");
        }
        for (int i = 0; i < telefono.length()-1; i++){
            if (Character.isLetter(telefono.charAt(i) )){
                throw new IllegalArgumentException("El teléfono no puede tener dígitos");
            }
        }
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        for (int i = 1; i < correo.length(); i++){
            int i2 = 0;
            if(i > 1) {
                i2 = i-1;
            }
            if (correo.charAt(i) != '@'){
                throw new IllegalArgumentException("");
            }
        }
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
                "RUT='" + rut + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correo='" + correo + '\'' +
                ", numRentas=" + numRentas +
                '}';
    }
}
