package cl.duoc.invaderzgames.model;

public class Cliente {
    private String rut;
    private String nombreCompleto;
    private String telefono;
    private String correo;
    private int numRentas;

    public Cliente(){

    }

    public Cliente(String rut, String nombreCompleto, String telefono, String correo) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        setCorreo(correo);
        //numRentas++;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut.length() != 9){
            throw new IllegalArgumentException("El rut debe tener sí o sí 9 dígitos");
        }


        boolean TieneSoloNumeros = true;
        //A continuación viene un código que fue sacado de https://medium.com/@AlexanderObregon/checking-if-text-contains-only-numbers-in-java-0cbca63ba3bc
        for (int i = 0; i < rut.length()-1; i++){
            //System.out.println(i +" "+ rut.charAt(i));
            if (Character.isLetter(rut.charAt(i))) { //Se comprueba que el caracter dentro del rut sea un dígito, con los 8 primeros caracteres
                TieneSoloNumeros = false;
            }
        }
        if (!TieneSoloNumeros){
            throw new IllegalArgumentException("Los 8 primeros dígitos no puede ser letras");
        }
        char ultimoNumero = rut.charAt(8);
        if (!(Character.isDigit(ultimoNumero) || ultimoNumero == 'k' || ultimoNumero == 'K')){
            throw new IllegalArgumentException("El último dígito debe ser un dígito o una k");
        }

        this.rut = rut;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        nombreCompleto = nombreCompleto.trim();
        int numeroEspacios = 0;
        for (int i = 0; i < nombreCompleto.length()-1; i++){
            if (nombreCompleto.charAt(i) == ' '){
                numeroEspacios++;
            }
        }
        if (numeroEspacios < 2){
            throw new IllegalArgumentException("Debes poner más de 3 palabras en este campo");
        }
        this.nombreCompleto = nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        telefono = telefono.trim();
        //telefono = telefono.replace(" ","");
        if (telefono.length() != 9){
            throw new IllegalArgumentException("El telefono debe tener 9 dígitos");
        }

        for (int i = 0; i < telefono.length()-1; i++){
            if (Character.isLetter(telefono.charAt(i) )){
                throw new IllegalArgumentException("El teléfono no puede tener letras");
            }
            if (telefono.charAt(i) == ' '){
                throw new IllegalArgumentException("El teléfono no puede tener espacios vacíos");
            }
        }
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo.isBlank()){
            throw new IllegalArgumentException("El correo no debe estar vacío");
        }

        correo = correo.trim();


        if (correo.length() > 320){
            throw new IllegalArgumentException("El correo no puede ser mayor a 20");
        }

        //Uso del contain
        if (correo.contains(" ")){
            throw new IllegalArgumentException("El correo no puede tener espacios");
        }

        int numArrobas = 0;
        for (int i = 0; i < correo.length(); i++){
            if(correo.charAt(i) == '@'){
                numArrobas++;
            }
        }
        if (numArrobas != 1){
            throw new IllegalArgumentException("No puede haber más de 2 arrobas");
        }

        for (int i = 0; i < correo.length(); i++){
            if(correo.charAt(i) == '@'){
                if (i == 0){
                    throw new IllegalArgumentException("El correo debe tener un nombre de usuario");
                } else if (i == correo.length()-1) {
                    throw new IllegalArgumentException("El correo debe tener un dominio");
                }
            }
        }


        //Por definir, en desarrollo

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
