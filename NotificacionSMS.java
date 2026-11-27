public class NotificacionSMS implements Notificacion {
    private final String numeroTelefono;

    public NotificacionSMS(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("[SMS -> " + numeroTelefono + "] Enviando mensaje de texto: " + mensaje);
    }
}