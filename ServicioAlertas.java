public class ServicioAlertas {
    public void notificarUsuario(FabricaNotificaciones fabrica, String mensaje) {
        Notificacion notificacion = fabrica.crearNotificacion();
        notificacion.enviar(mensaje);
    }
}