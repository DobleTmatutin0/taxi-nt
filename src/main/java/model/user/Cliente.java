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
        if (viajes.isEmpty()) {
            return null;
        }

        return viajes.getLast();
    }


    // ###############################
    // Setters
    // ###############################

    public void setViaje(Viaje viaje) {
        this.viajes.add(viaje);
    }


    // ###############################
    // Class Methods
    // ###############################

    public boolean enViaje() {

        return false;
    }

    public void agregarViaje(Viaje viaje) {
        this.setViaje(viaje);
    }

}
