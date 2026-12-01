package com.nataliguillen.Fideflix_nataliguillenrodriguez;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

    // Atributos
    private static final int PUERTO = 5000;

    // Método para iniciar el servidor
    public static void iniciarServidor() {

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            
            // Cargar usuarios registrados
            GestorUsuarios.cargarUsuarios();
            
            // Confirmar inicio del servidor
            VentanaServidor.actualizarEstado("Servidor iniciado");

            System.out.println("Servidor FIDEFLIX iniciado.");
            System.out.println("Esperando clientes en el puerto " + PUERTO);
            

            // Aceptar conexiones de clientes
            while (true) {

                Socket cliente = servidor.accept();

                System.out.println("Cliente conectado: "
                        + cliente.getInetAddress());

        // Crear un hilo para atender al cliente
        ManejadorCliente manejador = new ManejadorCliente(cliente);
        manejador.start();
            }

        } catch (IOException e) {
            // Mostrar error del servidor
            System.out.println("Error en el servidor: " + e.getMessage());

            // Actualizar estado de la ventana
            VentanaServidor.actualizarEstado("Error al iniciar servidor");
        }
    }

    // Método principal
    public static void main(String[] args) {
        iniciarServidor();
    }
    
}