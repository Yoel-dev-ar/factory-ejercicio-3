public class Main {
    public static void main(String[] args) {
        ServicioAlertas servicioAlertas = new ServicioAlertas();

        FabricaNotificaciones fabricaEmail = new FabricaNotificacionEmail("usuario@ejemplo.com");
        FabricaNotificaciones fabricaSms = new FabricaNotificacionSMS("+5492615550199");

        servicioAlertas.notificarUsuario(fabricaEmail, "Tu código de verificación es 4829.");
        servicioAlertas.notificarUsuario(fabricaSms, "Recordatorio: tenés un turno programado mañana.");
    }
}