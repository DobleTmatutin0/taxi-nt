package model;

import java.util.ArrayList;
import java.util.List;

import model.enumeration.CategoriaVehiculo;
import model.enumeration.EstadoConductor;
import model.enumeration.RolUsuario;

public class Usuario {
    private String nombre;
    private String telefono;
    private String email;

    private Cliente cliente;
    private List<Conductor> conductores;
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

    public Conductor getConductores() {
        return conductores.getLast();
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

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void addConductor(Conductor conductor) {
        this.conductores.add(conductor);
    }

    public void setRolActivo(RolUsuario rolActivo) {
        this.rolActivo = rolActivo;
    }


    // ############################
    // Class Methods
    // ############################

    public Usuario(String nombre, String telefono, String email) {
        this.setNombre(nombre);
        this.setTelefono(telefono);
        this.setEmail(email);
    }

    public void altaConductor(String licencia, Vehiculo vehiculo) {

    }

    public void cambiarRolActivo(RolUsuario rolNuevo) {

    }


    // ############################
    // Private Classes
    // ############################

    private class Cliente {
        private List<Viaje> viajes = new ArrayList<>();

        public boolean enViaje() {

            return false;
        }

        public void agregarViaje(Viaje viaje) {

        }

    }

    private class Conductor {
        private String licenciaConducir;

        private List<Vehiculo> vehiculo;
        private CategoriaVehiculo categoriaVehiculoActivo;
        private EstadoConductor estadoConductor;
        private List<Viaje> viajes;


        public void agregarVehiculo(Vehiculo vehiculo) {

        }

        public void agregarViaje(Viaje viaje) {

        }
    }
}
