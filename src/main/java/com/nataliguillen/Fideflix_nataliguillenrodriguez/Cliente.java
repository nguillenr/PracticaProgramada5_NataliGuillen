package com.nataliguillen.Fideflix_nataliguillenrodriguez;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente {

    // Atributos
    private static final String HOST = "localhost";
    private static final int PUERTO = 5000;

    // Método para enviar mensajes
    public static String enviarMensaje(String mensaje) {

        try (Socket socket = new Socket(HOST, PUERTO); BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())); PrintWriter salida = new PrintWriter(
                socket.getOutputStream(), true)) {

            // Enviar mensaje al servidor
            salida.println(mensaje);

            // Recibir respuesta del servidor
            return entrada.readLine();

        } catch (IOException e) {
            System.out.println("Error de comunicacion: "
                    + e.getMessage());
            return null;
        }
    }

    // Registrar usuario
    public static String registrarUsuario(
            String nombre, String correo, String contrasena) {

        // Validar datos
        if (nombre == null || correo == null || contrasena == null
                || nombre.trim().isEmpty()
                || correo.trim().isEmpty()
                || contrasena.isEmpty()
                || nombre.contains("|")
                || correo.contains("|")
                || contrasena.contains("|")
                || nombre.contains("\n")
                || correo.contains("\n")
                || contrasena.contains("\n")
                || nombre.contains("\r")
                || correo.contains("\r")
                || contrasena.contains("\r")) {

            return "ERROR|Datos incorrectos";
        }

        // Enviar solicitud
        String solicitud = "REGISTRAR|"
                + nombre.trim() + "|"
                + correo.trim() + "|"
                + contrasena;

        return enviarMensaje(solicitud);
    }

    // Iniciar sesion
    public static String iniciarSesion(
            String nombre, String contrasena) {

        // Validar datos
        if (nombre == null || contrasena == null
                || nombre.trim().isEmpty()
                || contrasena.isEmpty()
                || nombre.contains("|")
                || contrasena.contains("|")
                || nombre.contains("\n")
                || contrasena.contains("\n")
                || nombre.contains("\r")
                || contrasena.contains("\r")) {

            return "ERROR|Datos incorrectos";
        }

        // Enviar solicitud
        String solicitud = "LOGIN|"
                + nombre.trim() + "|"
                + contrasena;

        return enviarMensaje(solicitud);
    }

    // Validar campos
    private static boolean campoValido(String campo) {
        return campo != null
                && !campo.trim().isEmpty()
                && !campo.contains("|")
                && !campo.contains("\n")
                && !campo.contains("\r");
    }

    // Registrar película
    public static String registrarPelicula(Pelicula pelicula) {

        if (!campoValido(pelicula.getTitulo())
                || !campoValido(pelicula.getGenero())
                || !campoValido(pelicula.getClasificacion())
                || !campoValido(pelicula.getDirector())
                || pelicula.getDuracion() <= 0) {

            return "ERROR|Datos incorrectos";
        }

        String solicitud = "REGISTRAR_PELICULA|"
                + pelicula.getTitulo() + "|"
                + pelicula.getGenero() + "|"
                + pelicula.getDuracion() + "|"
                + pelicula.getClasificacion() + "|"
                + pelicula.getDirector();

        return enviarMensaje(solicitud);
    }

    // Consultar películas
    public static String listarPeliculas() {
        return enviarMensaje("LISTAR_PELICULAS");
    }

    // Actualizar película
    public static String actualizarPelicula(Pelicula pelicula) {

        if (pelicula.getId() <= 0
                || !campoValido(pelicula.getTitulo())
                || !campoValido(pelicula.getGenero())
                || !campoValido(pelicula.getClasificacion())
                || !campoValido(pelicula.getDirector())
                || pelicula.getDuracion() <= 0) {

            return "ERROR|Datos incorrectos";
        }

        String solicitud = "ACTUALIZAR_PELICULA|"
                + pelicula.getId() + "|"
                + pelicula.getTitulo() + "|"
                + pelicula.getGenero() + "|"
                + pelicula.getDuracion() + "|"
                + pelicula.getClasificacion() + "|"
                + pelicula.getDirector();

        return enviarMensaje(solicitud);
    }

    // Eliminar película
    public static String eliminarPelicula(int id) {

        if (id <= 0) {
            return "ERROR|Identificador incorrecto";
        }

        return enviarMensaje("ELIMINAR_PELICULA|" + id);
    }

    // Registrar serie
    public static String registrarSerie(Serie serie) {

        if (!campoValido(serie.getTitulo())
                || !campoValido(serie.getGenero())
                || !campoValido(serie.getClasificacion())
                || serie.getDuracion() <= 0
                || serie.getNumeroTemporadas() <= 0) {

            return "ERROR|Datos incorrectos";
        }

        String solicitud = "REGISTRAR_SERIE|"
                + serie.getTitulo() + "|"
                + serie.getGenero() + "|"
                + serie.getDuracion() + "|"
                + serie.getClasificacion() + "|"
                + serie.getNumeroTemporadas();

        return enviarMensaje(solicitud);
    }

    // Consultar series
    public static String listarSeries() {
        return enviarMensaje("LISTAR_SERIES");
    }

    // Actualizar serie
    public static String actualizarSerie(Serie serie) {

        if (serie.getId() <= 0
                || !campoValido(serie.getTitulo())
                || !campoValido(serie.getGenero())
                || !campoValido(serie.getClasificacion())
                || serie.getDuracion() <= 0
                || serie.getNumeroTemporadas() <= 0) {

            return "ERROR|Datos incorrectos";
        }

        String solicitud = "ACTUALIZAR_SERIE|"
                + serie.getId() + "|"
                + serie.getTitulo() + "|"
                + serie.getGenero() + "|"
                + serie.getDuracion() + "|"
                + serie.getClasificacion() + "|"
                + serie.getNumeroTemporadas();

        return enviarMensaje(solicitud);
    }

    // Eliminar serie
    public static String eliminarSerie(int id) {

        if (id <= 0) {
            return "ERROR|Identificador incorrecto";
        }

        return enviarMensaje("ELIMINAR_SERIE|" + id);
    }

    // Registrar documental
    public static String registrarDocumental(Documental documental) {

        if (!campoValido(documental.getTitulo())
                || !campoValido(documental.getGenero())
                || !campoValido(documental.getClasificacion())
                || !campoValido(documental.getTema())
                || documental.getDuracion() <= 0) {

            return "ERROR|Datos incorrectos";
        }

        String solicitud = "REGISTRAR_DOCUMENTAL|"
                + documental.getTitulo() + "|"
                + documental.getGenero() + "|"
                + documental.getDuracion() + "|"
                + documental.getClasificacion() + "|"
                + documental.getTema();

        return enviarMensaje(solicitud);
    }

    // Consultar documentales
    public static String listarDocumentales() {
        return enviarMensaje("LISTAR_DOCUMENTALES");
    }

    // Actualizar documental
    public static String actualizarDocumental(Documental documental) {

        if (documental.getId() <= 0
                || !campoValido(documental.getTitulo())
                || !campoValido(documental.getGenero())
                || !campoValido(documental.getClasificacion())
                || !campoValido(documental.getTema())
                || documental.getDuracion() <= 0) {

            return "ERROR|Datos incorrectos";
        }

        String solicitud = "ACTUALIZAR_DOCUMENTAL|"
                + documental.getId() + "|"
                + documental.getTitulo() + "|"
                + documental.getGenero() + "|"
                + documental.getDuracion() + "|"
                + documental.getClasificacion() + "|"
                + documental.getTema();

        return enviarMensaje(solicitud);
    }

    // Eliminar documental
    public static String eliminarDocumental(int id) {

        if (id <= 0) {
            return "ERROR|Identificador incorrecto";
        }

        return enviarMensaje("ELIMINAR_DOCUMENTAL|" + id);
    }

    // Método principal para probar la comunicación
    public static void main(String[] args) {

        String respuesta = enviarMensaje("Hola servidor FIDEFLIX");

        if (respuesta != null) {
            System.out.println("Respuesta: " + respuesta);
        } else {
            System.out.println("No se pudo comunicar con el servidor.");
        }
    }

}
