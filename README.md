# DS.3E1--Ejercicio-9-Fabrica-Avanzada-de-Conectores-IoT-para-Telemetr-a

**Explicación y Razonamiento de la Solución:**

&gt; **Razonamiento:** Para soportar múltiples protocolos industriales desacoplados y permitir el registro de nuevos canales en tiempo de ejecución sin alterar el código existente, se aplica **Factory Method** junto con el principio Abierto/Cerrado (OCP):

* **Interfaz del Producto (** **ConectorIoT** **):** Estandariza la conexión, desconexión y reconexión de canales de telemetría.
* **Registro Dinámico (** **RegistroFabricasIoT** **):** Utiliza un `Map

* <img width="1280" height="270" alt="captura" src="https://github.com/user-attachments/assets/bea96f05-37e2-4dfd-9007-0c02b6b39528" />
