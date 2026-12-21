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
import java.util.Scanner;

/**
 *
 * @author marcm
 */
public class AdivinarCliente {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000); Scanner teclado = new Scanner(System.in)) {
            BufferedReader entradaServidor = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salidaServidor = new PrintWriter(socket.getOutputStream(), true);

            // Recepción del mensaje bienvenida = verificación de conexión
            System.out.println(entradaServidor.readLine());

            // Iniciamos el bucle del lado del cliente
            while (true) {
                System.out.println("Tu intento: ");
                String intento = teclado.nextLine();

                // Envío del intento
                salidaServidor.println(intento);

                String respuesta = entradaServidor.readLine();
                System.out.println(respuesta);

                // Al confirmar el éxito se rompe el bucle
                if (respuesta.contains("Acertaste! Eres un genio!")) {
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
