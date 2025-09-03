package com.mycompany.clientes2025;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente2025 {
 public static void main(String[] args) {
        String host = "localhost";
        int puerto = 8080;

        try (Socket socket = new Socket(host, puerto)) {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in);

            String mensajeServidor;
            boolean jugando = true;

            while (jugando) {
                mensajeServidor = entrada.readLine(); // mensaje de bienvenida
                System.out.println("Servidor: " + mensajeServidor);

                int intentos = 0;
                boolean gano = false;

                while (intentos < 3) {
                    System.out.print("Escribe el número: ");
                    String intento = scanner.nextLine().trim();

                    if (intento.isEmpty()) {
                        System.out.println("Ingresa un número válido.");
                        continue;
                    }

                    salida.println(intento); // Enviar intento al servidor

                    mensajeServidor = entrada.readLine();
                    System.out.println("Servidor: " + mensajeServidor);

                    // Verificar si la entrada fue inválida o fuera de rango
                    if (mensajeServidor.contains("Entrada inválida") || mensajeServidor.contains("fuera de rango")) {
                        continue; // No cuenta como intento
                    }

                    intentos++; // Solo contar intentos válidos

                    if (mensajeServidor.contains("¡Correcto!")) {
                        gano = true;
                        break;
                    }

                    if (mensajeServidor.contains("Intentos restantes: 0")) {
                        mensajeServidor = entrada.readLine(); // Leer "Fallaste..."
                        System.out.println("Servidor: " + mensajeServidor);
                        break;
                    }
                }

                // Leer si desea continuar
                while (true) {
                    mensajeServidor = entrada.readLine(); // Pregunta "¿Quieres jugar otra vez?"
                    System.out.println("Servidor: " + mensajeServidor);

                    System.out.print("Tu respuesta (s/n): ");
                    String respuesta = scanner.nextLine().trim().toLowerCase();

                    salida.println(respuesta); // Enviar respuesta al servidor

                    if (respuesta.equals("s")) {
                        break; // Volver a jugar
                    } else if (respuesta.equals("n")) {
                        mensajeServidor = entrada.readLine(); // Leer "Gracias por jugar"
                        if (mensajeServidor != null) {
                            System.out.println("Servidor: " + mensajeServidor);
                        }
                        jugando = false;
                        break;
                    } else {
                        // Leer "Respuesta inválida" desde el servidor
                        mensajeServidor = entrada.readLine();
                        System.out.println("Servidor: " + mensajeServidor);
                    }
                }
            }

            socket.close();
            System.out.println("Conexión cerrada. Fin del juego.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}