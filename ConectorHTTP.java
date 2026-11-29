public class ConectorHTTP implements ConectorIoT { public void conectar() { System.out.println("HTTP conectado (simulado)"); } public String leerMetricas() { return "HTTP estado=conectado"; } }
