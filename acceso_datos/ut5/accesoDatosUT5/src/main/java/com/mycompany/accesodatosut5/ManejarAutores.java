/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.accesodatosut5;

import org.basex.api.client.ClientSession;

/**
 *
 * @author marcmr
 */
public class ManejarAutores {
    public static void main(String[] args) {
        try {
            ClientSession sesion = new ClientSession("localhost", 1984, "admin", "12345");
            System.out.println("Conectado a la base de datos");

            String docXML = "<autores><autor id=\"1\"><nombre>Ana Pérez</nombre><nacionalidad>España</nacionalidad></autor><autor id=\"2\"><nombre>John Smith</nombre><nacionalidad>Reino Unido</nacionalidad></autor></autores>";

            // Crear base de datos
            sesion.execute("CREATE DB AutoresDB");

            // Crear documento
            java.io.InputStream input = new java.io.ByteArrayInputStream(
                    docXML.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            sesion.add("autores.xml", input);
            System.out.println("Documento 'autores.xml' creado.");

            // Consultar autores españoles
            String consultarEspanyoles = "XQUERY for $a in //autor where $a/nacionalidad = 'España' return $a/nombre";
            String resultadoConsEspanyoles = sesion.execute(consultarEspanyoles);
            System.out.println("Autores españoles: " + resultadoConsEspanyoles);

            // Consultar autor con id='1'ANTES de la actualizacion:
            System.out.println("Estado del autor con id='1'ANTES de la actualizacion:");
            System.out.println(sesion.execute("XQUERY //autor[@id='1']"));

            // Insertar premios al autor con id='1'
            String peticionActualizar = "XQUERY insert node <premios>2</premios> into //autor[@id='1']";
            sesion.execute(peticionActualizar);
            System.out.println("El autor con id='1'ha sido actualizado.");

            // Consultar autor con id='1'DESPUES de la actualizacion:
            System.out.println("Estado del autor con id='1'DESPUES de la actualizacion:");
            System.out.println(sesion.execute("XQUERY //autor[@id='1']"));

            // Cierre de conexion
            sesion.close();
            System.out.println("Conexion cerrada.");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}