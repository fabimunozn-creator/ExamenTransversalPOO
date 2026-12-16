package cl.duoc.invaderzgames.model;

import cl.duoc.invaderzgames.repository.InvadergamesRepository;

import java.sql.SQLException;
import java.util.ArrayList;

public class GestorRentasYClientes {
    private int numConsolas;
    private int numVideojuegos;
    ArrayList<Renta> rentas = new ArrayList<>();
    ArrayList<Cliente> clientes = new ArrayList<>();

    public GestorRentasYClientes() throws SQLException{
        setRentas();
        setNumConsolas(numConsolas);
        setNumVideojuegos(numVideojuegos);
        numConsolas = 0;
        numVideojuegos = 0;
    }

    public int getNumConsolas() {
        return numConsolas;
    }

    public int getNumVideojuegos() {
        return numVideojuegos;
    }

    public void setNumConsolas(int numConsolas) {
        this.numConsolas = numConsolas;
    }

    public void setNumVideojuegos(int numVideojuegos) {
        this.numVideojuegos = numVideojuegos;
    }

    public ArrayList<Renta> getRentas() {
        return rentas;
    }



    public void setRentas() throws SQLException {

        rentas = new InvadergamesRepository().obtenerRentas();
        numConsolas = 0;
        numVideojuegos = 0;
        for (Renta r : rentas){
            if (r instanceof Videojuego){
                numVideojuegos++;
            }
            else if (r instanceof ConsolaRetro){
                numConsolas++;
            }
        }

        if (numVideojuegos > 15){
            throw new IllegalArgumentException("No pueden haber más de 15 videojuegos");
        }
        if (numConsolas > 6){
            throw new IllegalArgumentException("No pueden haber más de 6 consolas registradas");
        }

    }
    public int contarRentasPorCliente(String rut) throws SQLException{
        rentas = new InvadergamesRepository().obtenerRentas();
        int contador = 0;
        for (Renta r : rentas){
            if(r.getCliente().getRut().equals(rut)){
                contador++;
                System.out.println(contador);
            }
        }
        return contador;
    }


}
