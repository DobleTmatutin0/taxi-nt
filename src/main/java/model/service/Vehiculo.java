package model.service;

import model.enumeration.CategoriaVehiculo;
import model.enumeration.TipoServicio;
import model.enumeration.TipoVehiculo;

public class Vehiculo {
    private String patente;
    private String modelo;
    private int capacidadPasajeros;

    private Ubicacion ubicacion;

    private TipoVehiculo tipoVehiculo;
    private CategoriaVehiculo categorioaVehiculo;
    private TipoServicio tipoServicio;

   	// #################################
	// Getters
	// #################################

    public String getPatente() {
		return patente;
	}

	public String getModelo() {
		return modelo;
	}

	public int getCapacidadPasajeros() {
		return capacidadPasajeros;
	}

	public Ubicacion getUbicacion() {
		return ubicacion;
	}

	public TipoVehiculo getTipoVehiculo() {
		return tipoVehiculo;
	}

	public CategoriaVehiculo getCategorioaVehiculo() {
		return categorioaVehiculo;
	}

	public TipoServicio getTipoServicio() {
		return tipoServicio;
	}


	// #################################
	// Setters
	// #################################

	public void setPatente(String patente) {
		this.patente = patente;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public void setCapacidadPasajeros(int capacidadPasajeros) {
		this.capacidadPasajeros = capacidadPasajeros;
	}

	public void setUbicacion(Ubicacion ubicacion) {
		this.ubicacion = ubicacion;
	}


	public void setTipoVehiculo(TipoVehiculo tipoVehiculo) {
		this.tipoVehiculo = tipoVehiculo;
	}

	public void setCategorioaVehiculo(CategoriaVehiculo categorioaVehiculo) {
		this.categorioaVehiculo = categorioaVehiculo;
	}

	public void setTipoServicio(TipoServicio tipoServicio) {
		this.tipoServicio = tipoServicio;
	}

	// #################################
	// Class Methods
	// #################################

    public Vehiculo(
        String patente, String modelo, int capacidadPasajeros,
        TipoVehiculo tipoVehiculo, CategoriaVehiculo categoriaVehiculo, TipoServicio tipoServicio
    ) {

    }

    public void agregarTipoServicio(TipoServicio tipoServicio) {

    }


}
