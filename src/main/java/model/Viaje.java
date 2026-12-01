package model;

public class Viaje {
    private UUID id;
    private String motivoCancelacion;

    private Servicio servicio;

    private CalificacionViaje calificacionConductor;
    private CalificacionViaje calificacionCliente;
    private Ubicacion origen;
    private Ubicacion destino;
    private List<RegistroViaje> registroViaje;


    public void solicitar(LocalDateTime fechaHora) {

    }

    public void aceptar(LocalDateTime fechaHora; Usuario conductor) {

    }

    public void iniciar(LocalDateTime fechaHora) {

    }

    public void cancelar(LocalDateTime fechaHora; Usuario usuario; String motivo) {

    }

    public void rechazar(LocalDateTime fechaHora) {

    }

    public EstadoViaje estadoActual() {

    }


    private class RegistroViaje {
        private LocalDateTime fechaHora;
        private EstadoViaje estadoViaje;
    }

}
