package cl.duoc.invaderzgames.model;

import cl.duoc.invaderzgames.repository.InvadergamesRepository;

import java.sql.SQLException;
import java.util.ArrayList;

public class GestorRentasYClientes {
    private int numConsolas;
    private int numVideojuegos;
    ArrayList<Renta> rentas;


    public GestorRentasYClientes() throws SQLException{
        setNumVideojuegos(numVideojuegos);
        setNumConsolas(numConsolas);
        setRentas(rentas);
        try {
            rentas = new InvadergamesRepository().obtenerRentas();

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


        } catch (SQLException e) {
            System.err.println("La Lista de rentas no existe");
        }


    }

    public int getNumConsolas() {
        return numConsolas;
    }

    public int getNumVideojuegos() {
        return numVideojuegos;
    }

    private void setNumConsolas(int numConsolas) {
        this.numConsolas = numConsolas;
    }

    private void setNumVideojuegos(int numVideojuegos) {
        this.numVideojuegos = numVideojuegos;
    }

    public ArrayList<Renta> getRentas() {
        return rentas;
    }

    private void setRentas(ArrayList<Renta> rentas) {
        this.rentas = rentas;
    }

}
