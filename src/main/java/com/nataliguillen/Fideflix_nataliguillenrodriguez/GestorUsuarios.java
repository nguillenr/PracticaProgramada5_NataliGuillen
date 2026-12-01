package com.nataliguillen.Fideflix_nataliguillenrodriguez;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class GestorUsuarios {

    // Atributos
    private static final String ARCHIVO = "usuarios.dat";
    private static final ArrayList<Usuario> usuarios = new ArrayList<>();

    // Cargar usuarios
    public static synchronized void cargarUsuarios() {

        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            return;
        }

        try (ObjectInputStream entrada = new ObjectInputStream(
                new FileInputStream(archivo))) {

            ArrayList<Usuario> datos =
                    (ArrayList<Usuario>) entrada.readObject();

            usuarios.clear();
            usuarios.addAll(datos);

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar usuarios: "
                    + e.getMessage());
        }
    }

    // Guardar usuarios
    public static synchronized boolean guardarUsuarios() {

        try (ObjectOutputStream salida = new ObjectOutputStream(
                new FileOutputStream(ARCHIVO))) {

            salida.writeObject(usuarios);
            return true;

        } catch (IOException e) {
            System.out.println("Error al guardar usuarios: "
                    + e.getMessage());
            return false;
        }
    }

    // Registrar usuario
    public static synchronized boolean registrarUsuario(
            String nombre, String correo, String contrasena) {

        if (nombre == null || correo == null || contrasena == null
                || nombre.trim().isEmpty()
                || correo.trim().isEmpty()
                || contrasena.isEmpty()) {
            return false;
        }

        for (Usuario usuario : usuarios) {
            if (usuario.getNombreUsuario().equalsIgnoreCase(nombre.trim())) {
                return false;
            }
        }

        Usuario nuevoUsuario = new Usuario(
                nombre.trim(), correo.trim(), contrasena);

        usuarios.add(nuevoUsuario);

        if (!guardarUsuarios()) {
            usuarios.remove(nuevoUsuario);
            return false;
        }

        return true;
    }
    
    // Validar inicio de sesion
    public static synchronized boolean validarUsuario(
            String nombre, String contrasena) {

        if (nombre == null || contrasena == null) {
            return false;
        }

        for (Usuario usuario : usuarios) {
            if (usuario.getNombreUsuario().equals(nombre)
                    && usuario.getContrasena() != null
                    && usuario.getContrasena().equals(contrasena)) {
                return true;
            }
        }

        return false;
    }

}
