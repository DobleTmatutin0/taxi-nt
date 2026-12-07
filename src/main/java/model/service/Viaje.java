package model.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import model.enumeration.Calificacion;
import model.enumeration.EstadoViaje;
import model.enumeration.RolUsuario;
import model.user.Usuario;

public class Viaje {
    private UUID id;
    private String motivoCancelacion;

    private RolUsuario rolCancela;
    private Vehiculo vehiculo;
    private Servicio servicio;

    private Usuario cliente;
    private Usuario conductor;

    private Calificacion calificacionConductor;
    private Calificacion calificacionCliente;
    private Ubicacion origen;
    private Ubicacion destino;
    private List<RegistroViaje> registrosViaje = new ArrayList<>();

    // #################################
    // Getters
    // #################################

    public UUID getId() {
		return id;
	}

	public String getMotivoCancelacion() {
		return motivoCancelacion;
	}

	public RolUsuario getRolCancela() {
		return rolCancela;
	}

	public Vehiculo getVehiculo() {
		return vehiculo;
	}

	public Servicio getServicio() {
		return servicio;
	}

	public Usuario getCliente() {
	    return this.cliente;
	}

	public Usuario getConductor() {
	    return this.conductor;
	}

	public Calificacion getCalificacionConductor() {
		return calificacionConductor;
	}

	public Calificacion getCalificacionCliente() {
		return calificacionCliente;
	}

	public Ubicacion getOrigen() {
		return origen;
	}

	public Ubicacion getDestino() {
		return destino;
	}

	public List<RegistroViaje> getRegistrosViaje() {
		return registrosViaje;
	}


    // #################################
    // Setters
    // #################################

    public void setId(UUID id) {
		this.id = id;
	}

	public void setMotivoCancelacion(String motivoCancelacion) {
		this.motivoCancelacion = motivoCancelacion;
	}

	public void setRolCancela(RolUsuario rolCancela) {
		this.rolCancela = rolCancela;
	}

	public void setVehiculo(Vehiculo vehiculo) {
		this.vehiculo = vehiculo;
	}

	public void setServicio(Servicio servicio) {
		this.servicio = servicio;
	}

	public void setCliente(Usuario cliente) {
	    this.cliente = cliente;
	}

	public void setConductor(Usuario conductor) {
	    this.conductor = conductor;
	}

	public void setCalificacionConductor(Calificacion calificacionConductor) {
		this.calificacionConductor = calificacionConductor;
	}

	public void setCalificacionCliente(Calificacion calificacionCliente) {
		this.calificacionCliente = calificacionCliente;
	}

	public void setOrigen(Ubicacion origen) {
		this.origen = origen;
	}

	public void setDestino(Ubicacion destino) {
		this.destino = destino;
	}

	public void setRegistroViaje(List<RegistroViaje> registroViaje) {
		this.registrosViaje = registroViaje;
	}


    // #################################
    // Class Methods
    // #################################

    public Viaje(Usuario cliente, Ubicacion origen, Ubicacion destino, Servicio servicio) {
        this.setCliente(cliente);
        this.setOrigen(origen);
        this.setDestino(destino);
        this.setServicio(servicio);

        this.cliente.getCliente().agregarViaje(this);
    }

    public void solicitar(LocalDateTime fechaHora) {
        RegistroViaje result = new RegistroViaje(fechaHora);
        result.setEstadoViaje(EstadoViaje.SOLICITADO);
        this.registrosViaje.add(result);
    }

    public void aceptar(LocalDateTime fechaHora, Usuario conductor) {

    }

    public void iniciar(LocalDateTime fechaHora) {
        RegistroViaje result = new RegistroViaje(fechaHora);
        result.setEstadoViaje(EstadoViaje.INICIADO);
        this.registrosViaje.add(result);
    }

    public void finalizar(LocalDateTime fechaHora, Calificacion calificacionConductor, Calificacion calificacionCliente) {

    }

    public void cancelar(LocalDateTime fechaHora, Usuario usuario, String motivo) {

    }

    public void rechazar(LocalDateTime fechaHora) {
        RegistroViaje result = new RegistroViaje(fechaHora);
        result.setEstadoViaje(EstadoViaje.RECHAZADO);
        this.registrosViaje.add(result);
    }

    public EstadoViaje estadoActual() {
        List<RegistroViaje> registroViaje = this.getRegistrosViaje();
        if (registroViaje.isEmpty()) {
            return null;
        }

        EstadoViaje result = registroViaje.getLast().getEstadoViaje();
        return result;
    }


    private class RegistroViaje {
        private LocalDateTime fechaHora;
        private EstadoViaje estadoViaje;



        // #################################
        // Getters
        // #################################

        public LocalDateTime getFechaHora() {
			return this.fechaHora;
		}
		public EstadoViaje getEstadoViaje() {
			return this.estadoViaje;
		}


        // #################################
        // Setters
        // #################################

        public void setFechaHora(LocalDateTime fechaHora) {
			this.fechaHora = fechaHora;
		}
		public void setEstadoViaje(EstadoViaje estadoViaje) {
			this.estadoViaje = estadoViaje;
		}

        // #################################
        // Class Methods
        // #################################

        public RegistroViaje(LocalDateTime fechaHora) {
            this.setFechaHora(fechaHora);

        }
    }

}
