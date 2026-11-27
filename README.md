Ejercicio 3: Sistema de Notificaciones Multiplataforma Básico (Patrón Factory Method)
Temática
Notificaciones — Envío estandarizado de alertas por Correo Electrónico y SMS mediante factorías independientes.

Consigna
Contexto del problema: Una plataforma de servicios requiere enviar alertas a sus usuarios a través de diferentes canales (como Correo Electrónico y Mensajes de Texto SMS) utilizando una interfaz unificada de envío.

Objetivo de aprendizaje: Utilizar el patrón Factory Method para estandarizar la creación de objetos que comparten un contrato común de comportamiento.

Requisitos funcionales:

Definir un contrato de notificación que reciba un mensaje de texto y ejecute su envío simulado.

Crear factorías concretas encargadas de producir notificadores por correo y por SMS de forma independiente.

Restricciones técnicas:

Las clases consumidoras de las notificaciones deben interactuar exclusivamente con la interfaz abstracta del canal de envío.

La creación de los objetos de notificación debe resolverse exclusivamente a través de los métodos de fábrica correspondientes.

Explicación lógica
Contrato unificado: La interfaz Notificacion expone enviar(String mensaje), implementada por NotificacionEmail y NotificacionSMS con los datos específicos de cada canal.

Factorías independientes: FabricaNotificaciones declara crearNotificacion(), y FabricaNotificacionEmail junto con FabricaNotificacionSMS resuelven la construcción de cada canal por separado.

Consumo desacoplado: ServicioAlertas obtiene el objeto mediante fabrica.crearNotificacion() e invoca enviar(...) sobre la interfaz Notificacion, sin depender de clases concretas.

Estructura del ejercicio
Notificacion.java: Interfaz común para canales de notificación.

NotificacionEmail.java y NotificacionSMS.java: Implementaciones concretas de envío.

FabricaNotificaciones.java: Factoría abstracta con el método crearNotificacion().

FabricaNotificacionEmail.java y FabricaNotificacionSMS.java: Factorías concretas por canal.

ServicioAlertas.java y Main.java: Consumidores que envían alertas usando el contrato y las fábricas.