/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logsRemotos;

import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.PrintWriter;
import java.io.InputStreamReader;
import java.io.IOException;
import java.io.FileWriter;

/**
 *
 * @author marcm
 */
public class LogsServidor {
    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(5000)) {
            System.out.println("Servidor de logs escuchando en el puerto 5000.");
            while (true) {
                Socket cliente = server.accept();
                System.out.println("Cliente conectado.");
                new EncargadoLog(cliente).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class EncargadoLog extends Thread {
    private Socket socket;

    public EncargadoLog(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try (BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter salida = new PrintWriter(socket.getOutputStream(), true)) {

            salida.println("Introduce tu nombre.");
            String nombreCliente = entrada.readLine();
            salida.println("Bienvenido, " + nombreCliente + ".");

            FileWriter fw = new FileWriter("logs.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter archivoLog = new PrintWriter(bw, true);
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

            String mensaje;
            while ((mensaje = entrada.readLine()) != null) {
                if (mensaje.equalsIgnoreCase("Salir")) {
                    System.out.println("Cliente desconectado.");
                    break;
                }
                String logEntry = "[" + dtf.format(LocalDateTime.now()) + "] " + nombreCliente + ": " + mensaje;
                archivoLog.println(logEntry);
                // Resources will be closed after the loop
            }
            // Close resources after processing all messages
            archivoLog.close();
            bw.close();
            fw.close();
            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
