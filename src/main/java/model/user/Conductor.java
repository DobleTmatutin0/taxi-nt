package model.user;

import java.util.ArrayList;
import java.util.List;

import model.enumeration.CategoriaVehiculo;
import model.enumeration.EstadoConductor;
import model.service.Vehiculo;
import model.service.Viaje;

public class Conductor {
    private String licenciaConducir;

    private List<Vehiculo> vehiculos = new ArrayList<>();
    private CategoriaVehiculo categoriaVehiculoActivo;
    private EstadoConductor estadoConductor;
    private List<Viaje> viajes;

    // ##########################
    // Getters
    // ##########################

    public String getLicenciaConducir() {
		return licenciaConducir;
	}
	public List<Vehiculo> getVehiculo() {
		return vehiculos;
	}
	public CategoriaVehiculo getCategoriaVehiculoActivo() {
		return categoriaVehiculoActivo;
	}
	public EstadoConductor getEstadoConductor() {
		return estadoConductor;
	}
	public List<Viaje> getViajes() {
		return viajes;
	}



    // ##########################
    // Setters
    // ##########################

    private void setLicenciaConducir(String licenciaConducir) {
		this.licenciaConducir = licenciaConducir;
	}
	private void setVehiculo(Vehiculo vehiculo) {
		this.vehiculos.add(vehiculo);
	}
	private void setCategoriaVehiculoActivo(CategoriaVehiculo categoriaVehiculo) {
		this.categoriaVehiculoActivo = categoriaVehiculo;
	}
	public void setEstadoConductor(EstadoConductor estadoConductor) {
		this.estadoConductor = estadoConductor;
	}
	private void setViajes(Viaje viaje) {
		this.viajes.add(viaje);
	}


    // ##########################
    // Class Methods
    // ##########################        public void agregarVehiculo(Vehiculo vehiculo) {

    Conductor(String licenciaConducir, Vehiculo vehiculo) {
        this.setLicenciaConducir(licenciaConducir);
        this.setVehiculo(vehiculo);
        this.setEstadoConductor(EstadoConductor.FUERA_DE_SERVICIO);
    }

    public void agregarVehiculo(Vehiculo vehiculo) {
        this.setVehiculo(vehiculo);
    }

    public void agregarViaje(Viaje viaje) {

    }
}
