package com.nataliguillen.Fideflix_nataliguillenrodriguez;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.sql.SQLException;

public class ManejadorCliente extends Thread {

    // Atributos
    private final Socket cliente;
    private final PeliculaDAO peliculaDAO = new PeliculaDAO();
    private final SerieDAO serieDAO = new SerieDAO();
    private final DocumentalDAO documentalDAO = new DocumentalDAO();

    // Constructor
    public ManejadorCliente(Socket cliente) {
        this.cliente = cliente;
    }

    // Método del hilo
    @Override
    public void run() {

        try (Socket conexion = cliente; BufferedReader entrada = new BufferedReader(
                new InputStreamReader(conexion.getInputStream())); PrintWriter salida = new PrintWriter(
                conexion.getOutputStream(), true)) {

            System.out.println("Atendiendo cliente: "
                    + conexion.getInetAddress());

            // Recibir solicitud
            String mensaje = entrada.readLine();

            if (mensaje == null) {
                return;
            }

            try {
                // Registrar usuario
                if (mensaje.startsWith("REGISTRAR|")) {

                    String[] datos = mensaje.split("\\|", -1);

                    if (datos.length != 4) {
                        salida.println("ERROR|Datos incorrectos");
                        return;
                    }

                    boolean registrado = GestorUsuarios.registrarUsuario(
                            datos[1], datos[2], datos[3]);

                    if (registrado) {
                        salida.println("OK|Usuario registrado");
                    } else {
                        salida.println("ERROR|No se pudo registrar el usuario");
                    }

                } else if (mensaje.startsWith("LOGIN|")) {

                    // Validar datos de inicio de sesion
                    String[] datos = mensaje.split("\\|", -1);

                    if (datos.length != 3) {
                        salida.println("ERROR|Datos incorrectos");
                        return;
                    }

                    // Verificar usuario
                    boolean valido = GestorUsuarios.validarUsuario(
                            datos[1], datos[2]);

                    if (valido) {
                        salida.println("OK|Inicio de sesion correcto");
                    } else {
                        salida.println("ERROR|Credenciales incorrectas");
                    }

                } else if (mensaje.startsWith("REGISTRAR_PELICULA|")) {

                    // Registrar película
                    String[] datos = mensaje.split("\\|", -1);

                    if (datos.length != 6) {
                        salida.println("ERROR|Datos incorrectos");
                        return;
                    }

                    Pelicula pelicula = new Pelicula(
                            datos[1], datos[2],
                            Integer.parseInt(datos[3]),
                            datos[4], datos[5]);

                    if (peliculaDAO.registrar(pelicula)) {
                        salida.println("OK|Pelicula registrada");
                    } else {
                        salida.println("ERROR|No se pudo registrar la pelicula");
                    }

                } else if (mensaje.equals("LISTAR_PELICULAS")) {

                    // Consultar películas
                    StringBuilder listado = new StringBuilder("OK");

                    for (Pelicula pelicula : peliculaDAO.listar()) {
                        listado.append("|").append(pelicula.getId())
                                .append("|").append(pelicula.getTitulo())
                                .append("|").append(pelicula.getGenero())
                                .append("|").append(pelicula.getDuracion())
                                .append("|").append(pelicula.getClasificacion())
                                .append("|").append(pelicula.getDirector());
                    }

                    salida.println(listado.toString());

                } else if (mensaje.startsWith("ACTUALIZAR_PELICULA|")) {

                    // Actualizar película
                    String[] datos = mensaje.split("\\|", -1);

                    if (datos.length != 7) {
                        salida.println("ERROR|Datos incorrectos");
                        return;
                    }

                    Pelicula pelicula = new Pelicula(
                            datos[2], datos[3],
                            Integer.parseInt(datos[4]),
                            datos[5], datos[6]);

                    pelicula.setId(Integer.parseInt(datos[1]));

                    if (peliculaDAO.actualizar(pelicula)) {
                        salida.println("OK|Pelicula actualizada");
                    } else {
                        salida.println("ERROR|No se pudo actualizar la pelicula");
                    }

                } else if (mensaje.startsWith("ELIMINAR_PELICULA|")) {

                    // Eliminar película
                    String[] datos = mensaje.split("\\|", -1);

                    if (datos.length != 2) {
                        salida.println("ERROR|Datos incorrectos");
                        return;
                    }

                    int id = Integer.parseInt(datos[1]);

                    if (peliculaDAO.eliminar(id)) {
                        salida.println("OK|Pelicula eliminada");
                    } else {
                        salida.println("ERROR|No se pudo eliminar la pelicula");
                    }

                } else if (mensaje.startsWith("REGISTRAR_SERIE|")) {

                    // Registrar serie
                    String[] datos = mensaje.split("\\|", -1);

                    if (datos.length != 6) {
                        salida.println("ERROR|Datos incorrectos");
                        return;
                    }

                    Serie serie = new Serie(
                            datos[1], datos[2],
                            Integer.parseInt(datos[3]),
                            datos[4],
                            Integer.parseInt(datos[5]));

                    if (serieDAO.registrar(serie)) {
                        salida.println("OK|Serie registrada");
                    } else {
                        salida.println("ERROR|No se pudo registrar la serie");
                    }

                } else if (mensaje.equals("LISTAR_SERIES")) {

                    // Consultar series
                    StringBuilder listado = new StringBuilder("OK");

                    for (Serie serie : serieDAO.listar()) {
                        listado.append("|").append(serie.getId())
                                .append("|").append(serie.getTitulo())
                                .append("|").append(serie.getGenero())
                                .append("|").append(serie.getDuracion())
                                .append("|").append(serie.getClasificacion())
                                .append("|").append(serie.getNumeroTemporadas());
                    }

                    salida.println(listado.toString());

                } else if (mensaje.startsWith("ACTUALIZAR_SERIE|")) {

                    // Actualizar serie
                    String[] datos = mensaje.split("\\|", -1);

                    if (datos.length != 7) {
                        salida.println("ERROR|Datos incorrectos");
                        return;
                    }

                    Serie serie = new Serie(
                            datos[2], datos[3],
                            Integer.parseInt(datos[4]),
                            datos[5],
                            Integer.parseInt(datos[6]));

                    serie.setId(Integer.parseInt(datos[1]));

                    if (serieDAO.actualizar(serie)) {
                        salida.println("OK|Serie actualizada");
                    } else {
                        salida.println("ERROR|No se pudo actualizar la serie");
                    }

                } else if (mensaje.startsWith("ELIMINAR_SERIE|")) {

                    // Eliminar serie
                    String[] datos = mensaje.split("\\|", -1);

                    if (datos.length != 2) {
                        salida.println("ERROR|Datos incorrectos");
                        return;
                    }

                    int id = Integer.parseInt(datos[1]);

                    if (serieDAO.eliminar(id)) {
                        salida.println("OK|Serie eliminada");
                    } else {
                        salida.println("ERROR|No se pudo eliminar la serie");
                    }

                } else if (mensaje.startsWith("REGISTRAR_DOCUMENTAL|")) {

                    // Registrar documental
                    String[] datos = mensaje.split("\\|", -1);

                    if (datos.length != 6) {
                        salida.println("ERROR|Datos incorrectos");
                        return;
                    }

                    Documental documental = new Documental(
                            datos[1], datos[2],
                            Integer.parseInt(datos[3]),
                            datos[4], datos[5]);

                    if (documentalDAO.registrar(documental)) {
                        salida.println("OK|Documental registrado");
                    } else {
                        salida.println("ERROR|No se pudo registrar el documental");
                    }

                } else if (mensaje.equals("LISTAR_DOCUMENTALES")) {

                    // Consultar documentales
                    StringBuilder listado = new StringBuilder("OK");

                    for (Documental documental : documentalDAO.listar()) {
                        listado.append("|").append(documental.getId())
                                .append("|").append(documental.getTitulo())
                                .append("|").append(documental.getGenero())
                                .append("|").append(documental.getDuracion())
                                .append("|").append(documental.getClasificacion())
                                .append("|").append(documental.getTema());
                    }

                    salida.println(listado.toString());

                } else if (mensaje.startsWith("ACTUALIZAR_DOCUMENTAL|")) {

                    // Actualizar documental
                    String[] datos = mensaje.split("\\|", -1);

                    if (datos.length != 7) {
                        salida.println("ERROR|Datos incorrectos");
                        return;
                    }

                    Documental documental = new Documental(
                            datos[2], datos[3],
                            Integer.parseInt(datos[4]),
                            datos[5], datos[6]);

                    documental.setId(Integer.parseInt(datos[1]));

                    if (documentalDAO.actualizar(documental)) {
                        salida.println("OK|Documental actualizado");
                    } else {
                        salida.println("ERROR|No se pudo actualizar el documental");
                    }

                } else if (mensaje.startsWith("ELIMINAR_DOCUMENTAL|")) {

                    // Eliminar documental
                    String[] datos = mensaje.split("\\|", -1);

                    if (datos.length != 2) {
                        salida.println("ERROR|Datos incorrectos");
                        return;
                    }

                    int id = Integer.parseInt(datos[1]);

                    if (documentalDAO.eliminar(id)) {
                        salida.println("OK|Documental eliminado");
                    } else {
                        salida.println("ERROR|No se pudo eliminar el documental");
                    }

                } else {

                    // Responder mensaje de prueba
                    salida.println("Servidor FIDEFLIX recibio: " + mensaje);
                }

            } catch (SQLException e) {
                salida.println("ERROR|Error en la base de datos");
                System.out.println(e.getMessage());
            } catch (NumberFormatException e) {
                salida.println("ERROR|Datos numericos incorrectos");
            }

        } catch (IOException e) {
            System.out.println("Error al atender cliente: "
                    + e.getMessage());
        }
    }

}
