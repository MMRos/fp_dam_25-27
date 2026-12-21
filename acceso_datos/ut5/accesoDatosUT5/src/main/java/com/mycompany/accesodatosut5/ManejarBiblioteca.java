/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.accesodatosut5;

import org.xmldb.api.DatabaseManager;
import org.xmldb.api.base.Collection;
import org.xmldb.api.base.Database;
import org.xmldb.api.base.Resource;
import org.xmldb.api.base.ResourceIterator;
import org.xmldb.api.base.ResourceSet;
import org.xmldb.api.modules.CollectionManagementService;
import org.xmldb.api.modules.XMLResource;
import org.xmldb.api.modules.XQueryService;

/**
 *
 * @author marcmr
 */
public class ManejarBiblioteca {
    public static void main(String[] args) {
        String URI = "xmldb:exist://localhost:8081/exist/xmlrpc/db";
        String driver = "org.exist.xmldb.DatabaseImpl";
        Collection coleccionRoot = null;
        Collection coleccionBiblioteca = null;

        try {
            Class<?> biblioteca = Class.forName(driver);
            Database baseDatos = (Database) biblioteca.getDeclaredConstructor().newInstance();
            DatabaseManager.registerDatabase(baseDatos);
            coleccionRoot = DatabaseManager.getCollection(URI, "admin", "12345");

            // Crear coleccion Biblioteca
            CollectionManagementService cms = (CollectionManagementService) coleccionRoot
                    .getService("CollectionManagementService", "1.0");
            cms.createCollection("Biblioteca");
            System.out.println("Validacion: Coleccion '/db/Biblioteca' creada o ya existe.");

            // Obtener coleccion Biblioteca
            coleccionBiblioteca = DatabaseManager.getCollection(URI + "/Biblioteca", "admin", "12345");

            // Crear recurso libros.xml
            String contenidoXML = "<biblioteca><libro><titulo>Acceso a Datos</titulo><autor>María López</autor><precio>29.95</precio></libro></biblioteca>";
            XMLResource recurso = (XMLResource) coleccionBiblioteca.createResource("libros.xml", "XMLResource");
            recurso.setContent(contenidoXML);
            coleccionBiblioteca.storeResource(recurso);
            System.out.println("Validación: Documento 'libros.xml' añadido correctamente.");

            // Modificar documento 'libros.xml'
            XQueryService xqs = (XQueryService) coleccionBiblioteca.getService("XQueryService", "1.0");
            String updateQuery = "update insert <editorial>Ediciones DAM</editorial> into /biblioteca/libro";
            xqs.query(updateQuery);
            System.out.println("Validacion: Documento modificado, se ha añadido la <editorial>.");

            // Consultar títulos
            String peticion = "for $l in /biblioteca/libro return $l/titulo";
            ResourceSet resultados = xqs.query(peticion);
            ResourceIterator iterador = resultados.getIterator();

            System.out.println("Titulos encontrados");

            while (iterador.hasMoreResources()) {
                Resource recursos = iterador.nextResource();
                System.out.println(recursos.getContent());
            }

            // Eliminar libros.xml
            coleccionBiblioteca.removeResource(coleccionBiblioteca.getResource("libros.xml"));
            System.out.println("'libros.xml' ha sido eliminado de la coleccion.");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            try {

                // Cerrar colecciones
                if (coleccionBiblioteca != null)
                    coleccionBiblioteca.close();
                if (coleccionRoot != null)
                    coleccionRoot.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}