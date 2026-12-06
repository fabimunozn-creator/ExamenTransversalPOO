package cl.duoc.invaderzgames.model;

import java.time.LocalDate;

public abstract class Renta implements Verificable{
    protected String ID;
    protected String nombreProducto;
    protected String plataforma;
    protected int diasArriendo;
    protected LocalDate fechaArriendo;
    protected String estadoArriendo;
    protected int precioPorDia;

    public Renta() {
    }

    public Renta(String ID, String nombreProducto, String plataforma, int diasArriendo, LocalDate fechaArriendo, String estadoArriendo, int precioPorDia) {
        setID(ID);
        setNombreProducto(nombreProducto);
        this.plataforma = plataforma;
        setDiasArriendo(diasArriendo);
        setFechaArriendo(fechaArriendo);
        this.estadoArriendo = estadoArriendo;
        setPrecioPorDia(precioPorDia);
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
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
        if (fechaArriendo.isAfter(fechaActual)){
            throw new IllegalArgumentException("La fecha no puede ser una después de la actual");
        }
        this.fechaArriendo = fechaArriendo;
    }

    public String getEstadoArriendo() {
        return estadoArriendo;
    }

    public void setEstadoArriendo(String estadoArriendo) {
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
}
