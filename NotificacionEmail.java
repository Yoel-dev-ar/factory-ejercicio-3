public class NotificacionEmail implements Notificacion {
    private final String destinatarioEmail;

    public NotificacionEmail(String destinatarioEmail) {
        this.destinatarioEmail = destinatarioEmail;
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("[EMAIL -> " + destinatarioEmail + "] Enviando correo: " + mensaje);
    }
}