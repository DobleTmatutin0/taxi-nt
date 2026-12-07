package model.user;


import model.enumeration.EstadoConductor;
import model.enumeration.EstadoViaje;
import model.enumeration.RolUsuario;
import model.service.Vehiculo;


public class Usuario {
    private String nombre;
    private String telefono;
    private String email;

    private Cliente cliente = new Cliente();
    private Conductor conductor;
    private RolUsuario rolActivo;


    // ############################
    // Getters
    // ############################

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Conductor getConductor() {
        return conductor;
    }

    public RolUsuario getRolActivo() {
        return rolActivo;
    }

    // ############################
    // Setters
    // ############################

    private void setNombre(String nombre) {
        this.nombre = nombre;
    }

    private void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    private void setEmail(String email) {
        this.email = email;
    }

    private void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    private void setConductor(Conductor conductor) {
        this.conductor = conductor;
    }

    private void setRolActivo(RolUsuario rolActivo) {
        this.rolActivo = rolActivo;
    }


    // ############################
    // Class Methods
    // ############################

    public Usuario(String nombre, String telefono, String email) {
        this.setNombre(nombre);
        this.setTelefono(telefono);
        this.setEmail(email);
        this.setRolActivo(RolUsuario.CLIENTE);
    }

    public void altaConductor(String licenciaConducir, Vehiculo vehiculo) {
        Conductor conductor = new Conductor(licenciaConducir, vehiculo);
        this.setConductor(conductor);
    }

    public void cambiarRolActivo(RolUsuario rolNuevo) {
        if(rolNuevo == RolUsuario.CONDUCTOR && rolActivo != RolUsuario.CONDUCTOR) {
            this.cambiarRolFromClienteToConductor(rolNuevo);
        }
        if (rolNuevo == RolUsuario.CLIENTE && rolActivo != RolUsuario.CLIENTE) {
            this.cambiarRolFromConductorToCliente(rolNuevo);
        }
    }

    private void cambiarRolFromClienteToConductor(RolUsuario rolNuevo) {
        if (this.getConductor() == null) {
            throw new IllegalStateException(
                "El usuario no se encuentra dado de alta como conductor"
            );
        }
        if (this.getConductor().getEstadoConductor() != EstadoConductor.FUERA_DE_SERVICIO) {
            throw new IllegalStateException(
                "Para cambiar el rol de Cliente a Conductor el Estado del Conductor debe ser 'fuera de servicio"
            );
        }

        if (this.getCliente().getViaje() != null && this.validarEstadoDelViaje(this.getCliente().getViaje().estadoActual()) == true) {
            throw new IllegalStateException(
                "No se puede efectuar el cambio de rol dado que el cliente tiene un viaje activo"
            );
        }
        this.setRolActivo(rolNuevo);
    }

    private void cambiarRolFromConductorToCliente(RolUsuario rolNuevo) {
        this.getConductor().setEstadoConductor(EstadoConductor.FUERA_DE_SERVICIO);
        this.setRolActivo(rolNuevo);
    }

    private boolean validarEstadoDelViaje(EstadoViaje estadoViaje){
        if (
            estadoViaje == EstadoViaje.SOLICITADO
            || estadoViaje == EstadoViaje.ACEPTADO
            || estadoViaje == EstadoViaje.INICIADO
        ) {
            return true;
        }
        return false;
    }

}
