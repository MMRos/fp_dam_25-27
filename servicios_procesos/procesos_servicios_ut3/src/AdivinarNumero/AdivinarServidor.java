/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AdivinarNumero;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.ServerSocket;
import java.util.Random;

/**
 *
 * @author marcm
 */
public class AdivinarServidor {
    public static void main(String[] args) {

        // Establecemos el puerto e iniciamos conexión
        try (ServerSocket servidor = new ServerSocket(5000)) {
            System.out.println("Servidor iniciando, esperando jugador...");
            try (Socket cliente = servidor.accept()) {

                // Confirmamos conexión
                System.out.println("Jugador conectado.");
                int numeroSecreto = new Random().nextInt(100) + 1;

                // Creamos función de salida y enviamos mensaje
                PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);
                salida.println("Bienvenido! Adivina un número entre 1 y 100.");
                String mensaje;

                // Creamos función de entrada para usar en el juego
                BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));

                // Iniciamos bucle de juego
                while ((mensaje = entrada.readLine()) != null) {
                    try {

                        // Se compara y se dan respuestas según resultado
                        int intento = Integer.parseInt(mensaje);
                        if (intento == numeroSecreto) {
                            salida.println("Acertaste! Eres un genio!");
                            break;
                        } else if (intento < numeroSecreto) {
                            salida.println("Te quedas corto. El número es mayor que " + mensaje + ".");
                        } else if (intento > numeroSecreto) {
                            salida.println("Te pasaste. El número es menor que " + mensaje + ".");
                        }
                    } catch (NumberFormatException e) {
                        salida.println("Por favor, envía un número válido.");
                    }
                }

                // Se cierra la conexión
            }
            System.out.println("Conexión cerrada.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
