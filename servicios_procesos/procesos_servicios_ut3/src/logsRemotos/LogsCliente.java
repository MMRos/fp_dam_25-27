/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logsRemotos;

import java.net.Socket;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;

/**
 *
 * @author marcm
 */
public class LogsCliente {
    public static void main(String[] args) {
        // Establecemos conexión
        try (Socket socket = new Socket("localhost", 5000)) {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
            Scanner teclado = new Scanner(System.in);

            // Recibimos el mensaje de bienvenida
            System.out.println(entrada.readLine());
            System.out.println("Nombre: ");

            // Enviamos el nombre
            String nombre = teclado.nextLine();
            salida.println(nombre);

            System.out.println("Conectado. Escribe el log o 'Salir' para terminar.");
            // Iniciamos bucle para escribir los logs
            while (true) {
                System.out.print("> ");
                String log = teclado.nextLine();
                salida.println(log);

                // Lógica de salida
                if (log.equalsIgnoreCase("Salir")) {
                    break;
                }
            }
            socket.close();
            teclado.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
