public class FabricaNotificacionEmail extends FabricaNotificaciones {
    private final String correoDestino;

    public FabricaNotificacionEmail(String correoDestino) {
        this.correoDestino = correoDestino;
    }

    @Override
    public Notificacion crearNotificacion() {
        return new NotificacionEmail(correoDestino);
    }
}