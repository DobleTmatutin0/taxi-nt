package model.service;

import model.enumeration.CategoriaVehiculo;
import model.enumeration.TipoServicio;
import model.enumeration.TipoVehiculo;

public class Servicio {
    private String nombre;
    private double tarifaBase;
    private double precioKm;
    private double precioMinuto;

    private TipoVehiculo tipoVehiculo;
    private CategoriaVehiculo categoriaVehiculo;
    private TipoServicio tipoServicio;

   	// #################################
	// Getters
	// #################################

	public String getNombre() {
	    return this.nombre;
	}

	public double getTarifaBase() {
	    return this.tarifaBase;
	}

	public double getPrecioKm() {
	    return this.precioKm;
	}

	public double getPrecioMinuto() {
	    return this.precioMinuto;
	}

	public TipoVehiculo getTipoVehiculo() {
	    return this.tipoVehiculo;
	}

	public CategoriaVehiculo getCategoriaVehiculo() {
	    return this.categoriaVehiculo;
	}

	public TipoServicio getTipoServicio() {
	    return this.tipoServicio;
	}


	// #################################
	// Setters
	// #################################

	public void setNombre(String nombre) {
	    this.nombre = nombre;
	}

	public void setTarifaBase(double tarifaBase) {
	    this.tarifaBase = tarifaBase;
	}

	public void setPrecioKm(double precioKm) {
	    this.precioKm = precioKm;
	}

	public void setPrecioMinuto(double precioMinuto) {
	    this.precioMinuto = precioMinuto;
	}

	public void setTipoVehiculo(TipoVehiculo tipoVehiculo) {
	    this.tipoVehiculo = tipoVehiculo;
	}

	public void setCategoriaVehiculo(CategoriaVehiculo categoriaVehiculo) {
	    this.categoriaVehiculo = categoriaVehiculo;
	}

	public void setTipoServicio(TipoServicio tipoServicio) {
	    this.tipoServicio = tipoServicio;
	}


	// #################################
	// Class Methods
	// #################################

    public Servicio(
        String nombre, double tarifaBase, double precioKm, double precioMinuto,
        TipoVehiculo tipoVehiculo, CategoriaVehiculo categoriaVehiculo, TipoServicio tipoServicio
    ) {
        this.setNombre(nombre);
        this.setTarifaBase(tarifaBase);
        this.setPrecioKm(precioKm);
        this.setPrecioMinuto(precioMinuto);
        this.setTipoVehiculo(tipoVehiculo);
        this.setCategoriaVehiculo(categoriaVehiculo);
        this.setTipoServicio(tipoServicio);
    }

    public double calcularCosto(double km, double minutos) {

        return 0.0;
    }
}
