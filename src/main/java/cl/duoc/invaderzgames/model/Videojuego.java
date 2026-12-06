package cl.duoc.invaderzgames.model;

import java.time.LocalDate;

public class Videojuego extends Renta {
    private String formato;
    private String genero;
    private boolean incluyeManual;

    public Videojuego() {
    }

    public Videojuego(String ID, String nombreProducto, String plataforma, int diasArriendo, LocalDate fechaArriendo, String estadoArriendo, int precioPorDia, String formato, String genero, boolean incluyeManual) {
        super(ID, nombreProducto, plataforma, diasArriendo, fechaArriendo, estadoArriendo, precioPorDia);
        this.formato = formato;
        this.genero = genero;
        this.incluyeManual = incluyeManual;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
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
        double descuento = 1;

        double precioFinal = (double) (super.precioPorDia * super.diasArriendo);

        int repeticion = 0;
        while (repeticion < super.diasArriendo){
            if (super.diasArriendo % 7 == 0){
                precioFinal *= 1 - 0.15;
            }
        }

        return precioFinal + recargoFijo;
    }

    @Override
    public boolean todoComponenteEnBuenEstado() {
        return false;
    }
}
