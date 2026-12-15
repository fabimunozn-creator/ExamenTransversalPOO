package cl.duoc.invaderzgames.model;

import java.time.LocalDate;

public class Videojuego extends Renta {
    private String formato;
    private String genero;
    private boolean incluyeManual;

    public Videojuego() {
    }

    public Videojuego(String id, String nombreProducto, String plataforma, int diasArriendo, LocalDate fechaArriendo, String estadoArriendo, int precioPorDia, Cliente cliente, String formato, String genero, boolean incluyeManual) {
        super(id, nombreProducto, plataforma, diasArriendo, fechaArriendo, estadoArriendo, precioPorDia, cliente);
        setFormato(formato);
        setGenero(genero);
        this.incluyeManual = incluyeManual;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        if (formato.isBlank()){
            throw new IllegalArgumentException("Debe escoger un formato de los 2");
        }
        this.formato = formato;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        if (genero.isBlank()){
            throw new IllegalArgumentException("Debe escoger un género de la lista");
        }
        this.genero = genero;
    }

    public boolean isIncluyeManual() {
        return incluyeManual;
    }

    public void setIncluyeManual(boolean incluyeManual) {
        this.incluyeManual = incluyeManual;
    }

    @Override
    public String toString() {
        return super.toString() + "Videojuego{" +
                "formato='" + formato + '\'' +
                ", genero='" + genero + '\'' +
                ", incluyeManual=" + incluyeManual +
                '}';
    }

    @Override
    public double calcularCosto() {
        int recargoFijo = 0;
        if (genero.equalsIgnoreCase("RPG")
        || incluyeManual) {
            recargoFijo = 2000;
        }
        //double descuento = 1;

        double precioFinal = (double) super.precioPorDia * super.diasArriendo;

        int repeticion = 0;
        while (repeticion < super.diasArriendo){
            //System.out.println(precioFinal);
            if (super.diasArriendo % 7 == 0){
                precioFinal *= 1 - 0.15;
            }
            repeticion += 1;
        }

        return precioFinal + recargoFijo;
    }

    @Override
    public String getDetalles() {
        String formato = "Formato: " + getFormato() + "\n";
        String genero = "Género: " + getGenero() + "\n";
        String manual = "Incluye Manual: " + (isIncluyeManual()?"Sí":"No") + "\n";
        return formato + genero + manual;
    }

    @Override
    public boolean todoComponenteEnBuenEstado() {
        return false;
    }
}
