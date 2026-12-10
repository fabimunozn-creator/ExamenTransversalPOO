package cl.duoc.invaderzgames.model;

import java.time.LocalDate;

public class ConsolaRetro extends Renta {
    private int cantidadControles;
    private String tipoCableado;

    public ConsolaRetro() {
    }

    public ConsolaRetro(String id, String nombreProducto, String plataforma, int diasArriendo, LocalDate fechaArriendo, String estadoArriendo, int precioPorDia, Cliente cliente, int cantidadControles, String tipoCableado) {
        super(id, nombreProducto, plataforma, diasArriendo, fechaArriendo, estadoArriendo, precioPorDia, cliente);
        setCantidadControles(cantidadControles);
        setTipoCableado(tipoCableado);
    }

    public int getCantidadControles() {
        return cantidadControles;
    }

    public void setCantidadControles(int cantidadControles) {
        if (cantidadControles < 1 || cantidadControles > 4){
            throw new IllegalArgumentException("La cantidad de controles debe ser entre 1 a 4");
        }
        this.cantidadControles = cantidadControles;
    }

    public String getTipoCableado() {
        return tipoCableado;
    }

    public void setTipoCableado(String tipoCableado) {
        if (tipoCableado.isBlank()){
            throw new IllegalArgumentException("Debe escoger un tipo de cableado de las opciones");
        }
        this.tipoCableado = tipoCableado;
    }

    @Override
    public String toString() {
        return super.toString() + "ConsolaRetro{" +
                "cantidadControles=" + cantidadControles +
                ", tipoCableado='" + tipoCableado + '\'' +
                '}';
    }

    @Override
    public double calcularCosto() {
        double precioPorCable = 0;
        if (tipoCableado.equalsIgnoreCase("HDMI Adaptado")) {
            precioPorCable = 3000;
        }
        double costoAdic = (double) 1500 * cantidadControles+1;
        double precioFinal = (double) super.precioPorDia * super.diasArriendo;

        return precioFinal + costoAdic + precioPorCable;
    }

    @Override
    public String getDetalles() {
        String controles = "Cantidad Controles: " + getCantidadControles() + "\n";
        String tipo = "Tipo Cableado: " + getTipoCableado() + "\n";
        return controles + tipo;
    }


    @Override
    public boolean todoComponenteEnBuenEstado() {
        return false;
    }
}
