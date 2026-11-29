public class ConectorMQTT implements ConectorIoT { public void conectar() { System.out.println("MQTT conectado (simulado)"); } public String leerMetricas() { return "MQTT estado=conectado"; } }
