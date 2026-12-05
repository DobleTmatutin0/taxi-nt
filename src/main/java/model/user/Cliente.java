package model.user;

import java.util.ArrayList;
import java.util.List;

import model.service.Viaje;

public class Cliente {
    private List<Viaje> viajes = new ArrayList<>();

    // ###############################
    // Getters
    // ###############################

    public Viaje getViaje() {
        return viajes.getLast();
    }


    // ###############################
    // Setters
    // ###############################

    // ###############################
    // Class Methods
    // ###############################

    public boolean enViaje() {

        return false;
    }

    public void agregarViaje(Viaje viaje) {

    }

}
