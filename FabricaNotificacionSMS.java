public class FabricaNotificacionSMS extends FabricaNotificaciones {
    private final String telefonoDestino;

    public FabricaNotificacionSMS(String telefonoDestino) {
        this.telefonoDestino = telefonoDestino;
    }

    @Override
    public Notificacion crearNotificacion() {
        return new NotificacionSMS(telefonoDestino);
    }
}