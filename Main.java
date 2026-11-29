public class Main {
    public static void main(String[] args) {
        RegistroConectoresIoT registro = new RegistroConectoresIoT();
        registro.registrar("MQTT", new FabricaMQTT());
        registro.registrar("HTTP", new FabricaHTTP());
        try { System.out.println(registro.crear("MQTT","mqtt-clave-segura").leerMetricas()); System.out.println(registro.crear("HTTP","http-clave-segura").leerMetricas()); } catch (Exception e) { System.out.println("Inicialización rechazada: " + e.getMessage()); }
    }
}
