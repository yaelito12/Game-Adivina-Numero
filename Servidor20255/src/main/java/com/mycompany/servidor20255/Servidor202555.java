
import java.io.*;
import java.net.*;
import java.util.Random;

public class Servidor202555 {
      public static void main(String[] args) {
        int puerto = 8080;

        try (ServerSocket serverSocket = new ServerSocket(puerto)) {
            System.out.println("Servidor iniciado. Esperando cliente...");

            Socket clienteSocket = serverSocket.accept();
            System.out.println("Cliente conectado.");

            BufferedReader entrada = new BufferedReader(new InputStreamReader(clienteSocket.getInputStream()));
            PrintWriter salida = new PrintWriter(clienteSocket.getOutputStream(), true);

            boolean seguirJugando = true;

            while (seguirJugando) {
                Random rand = new Random();
                int numeroSecreto = rand.nextInt(10) + 1;

                int intentos = 0;
                boolean acertado = false;

                salida.println("¡Bienvenido! Adivina el número del 1 al 10. Tienes 3 intentos.");

                while (intentos < 3) {
                    String mensaje = entrada.readLine();
                    if (mensaje == null) break;

                    int intento;
                    try {
                        intento = Integer.parseInt(mensaje);
                    } catch (NumberFormatException e) {
                        salida.println("Entrada inválida. Ingresa un número del 1 al 10:");
                        continue; // No cuenta como intento
                    }

                    if (intento < 1 || intento > 10) {
                        salida.println("Número fuera de rango. Debe estar entre 1 y 10.");
                        continue; // No cuenta como intento
                    }

                    intentos++;

                 if (intento == numeroSecreto) {
    salida.println("¡Correcto! Adivinaste el número.");
    acertado = true;
    break;
} else {
    if (intentos >= 3) {
        break;  // Ya no quedan intentos, salimos del bucle
    }

    if (intento < numeroSecreto) {
        salida.println("El número es mayor. Intentos restantes: " + (3 - intentos));
    } else {
        salida.println("El número es menor. Intentos restantes: " + (3 - intentos));
    }

    if (intentos == 3) {
        break;  // Seguridad adicional
    }
}
                }

                if (!acertado) {
                    salida.println("Fallaste. El número era: " + numeroSecreto);
                }

                // Preguntar si quiere jugar de nuevo
             // Preguntar si quiere jugar otra vez
String respuesta = "";
do {
    salida.println("¿Quieres jugar otra vez? (s/n):");
    respuesta = entrada.readLine();
    
    if (respuesta == null) {
        seguirJugando = false;
        break;
    }

    respuesta = respuesta.trim().toLowerCase();

    if (!respuesta.equals("s") && !respuesta.equals("n")) {
        salida.println("Respuesta inválida. Ingresa 's' para sí o 'n' para no.");
    }

} while (!respuesta.equals("s") && !respuesta.equals("n"));

if (respuesta.equals("n")) {
    seguirJugando = false;
    salida.println("Gracias por jugar. ¡Hasta luego!");
}
            }

            clienteSocket.close();
            System.out.println("Conexión cerrada.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}