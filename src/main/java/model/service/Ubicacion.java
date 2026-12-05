package model.service;

public class Ubicacion {

    private double latitud;
    private double longitud;


    // #######################
    // Getters
    // #######################

    public double getLatitud() {
        return this.latitud;
    }

    public double getLongitud() {
        return this.longitud;
    }


    // #######################
    // Setters
    // #######################

    public void setLatitud(double latitud) {
        this.latitud = latitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }


    // #######################
    // Class Methods
    // #######################

    public Ubicacion(double latitud, double longitud) {
        this.setLatitud(latitud);
        this.setLongitud(longitud);
    }

    public double calcularDistancia(Ubicacion ubicacion) {

        return 0.0;
    }
}
