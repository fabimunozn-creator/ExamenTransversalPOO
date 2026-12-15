package cl.duoc.invaderzgames.model;

import java.time.LocalDate;

public abstract class Renta implements Verificable{
    protected String id;
    protected String nombreProducto;
    protected String plataforma;
    protected int diasArriendo;
    protected LocalDate fechaArriendo;
    protected String estadoArriendo;
    protected int precioPorDia;
    protected Cliente cliente;

    public Renta() {
    }

    public Renta(String id, String nombreProducto, String plataforma, int diasArriendo, LocalDate fechaArriendo, String estadoArriendo, int precioPorDia, Cliente cliente) {
        setId(id);
        setNombreProducto(nombreProducto);
        setPlataforma(plataforma);
        setDiasArriendo(diasArriendo);
        setFechaArriendo(fechaArriendo);
        setEstadoArriendo(estadoArriendo);
        setPrecioPorDia(precioPorDia);
        setCliente(cliente);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.length() != 8){
            throw new IllegalArgumentException("El ID debe medir 8 elementos o dígitos");
        }
        String prefijo = id.substring(0, 4);
        String digitos = id.substring(4);
        if (!(prefijo.equals("JUE-") || prefijo.equals("CON-"))){
            throw new IllegalArgumentException("El prefijo debe ser JUE- o CON-");
        }
        if (digitos.length() != 4){
            throw new IllegalArgumentException("El ID debe eestar seguido de 4 dígitos");
        }
        for (int i = 4; i < id.length(); i++){
            if (!Character.isDigit(id.charAt(i))){
                throw new IllegalArgumentException("La parte númerica solo deben ser letras");
            }
        }
        this.id = id;
        //System.out.println(this.id);
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        if (nombreProducto.trim().isBlank()){
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío");
        }
        this.nombreProducto = nombreProducto;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        if (plataforma.isBlank()){
            throw new IllegalArgumentException("Debe escoger una plataforma");
        }
        this.plataforma = plataforma;
    }

    public int getDiasArriendo() {
        return diasArriendo;
    }

    public void setDiasArriendo(int diasArriendo) {
        if (diasArriendo < 1 || diasArriendo > 30){
            throw new IllegalArgumentException("Los días de Arriendo debe ser entre 1 y 30");
        }
        this.diasArriendo = diasArriendo;
    }

    public LocalDate getFechaArriendo() {
        return fechaArriendo;
    }

    public void setFechaArriendo(LocalDate fechaArriendo) {
        LocalDate fechaActual = LocalDate.now();
        if (fechaArriendo == null){
            throw new IllegalArgumentException("Debe seleccionar una fecha");
        }
        if (!fechaArriendo.isBefore(fechaActual)){
            throw new IllegalArgumentException("La fecha no puede ser una después de la actual");
        }
        this.fechaArriendo = fechaArriendo;
    }

    public String getEstadoArriendo() {
        return estadoArriendo;
    }

    public void setEstadoArriendo(String estadoArriendo) {
        if (estadoArriendo.isBlank()){
            throw new IllegalArgumentException("Ocurrió un error inesperado");
        }
        this.estadoArriendo = estadoArriendo;
    }

    public int getPrecioPorDia() {
        return precioPorDia;
    }

    public void setPrecioPorDia(int precioPorDia) {
        if (precioPorDia < 1000 || precioPorDia > 50000){
            throw new IllegalArgumentException("El precio por día debe rondar entre los 1000 y los 50000");
        }
        this.precioPorDia = precioPorDia;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null){
            throw new IllegalArgumentException("Debe haber un cliente asociado");
        }
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "Renta{" +
                ", nombreProducto='" + nombreProducto + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", diasArriendo=" + diasArriendo +
                ", fechaArriendo=" + fechaArriendo +
                ", estadoArriendo='" + estadoArriendo + '\'' +
                ", precioPorDia=" + precioPorDia +
                '}';
    }

    public abstract double calcularCosto();

    public String getTipo(){
        String tipo = getClass().getSimpleName();
        return tipo;
    }

    public double getTotal(){
        return calcularCosto();
    }

    public abstract String getDetalles();

    public String getDatos(){
        String nombre = cliente.getNombreCompleto() + " ";
        String rut = cliente.getRut() + " ";
        String correo = cliente.getCorreo() + " ";
        String telefono = cliente.getTelefono() + " ";
        return nombre + rut + correo + telefono;
    }
}
