package com.nataliguillen.Fideflix_nataliguillenrodriguez;

public class PruebaConcurrencia {

    // Método principal
    public static void main(String[] args) {

        // Crear clientes simultaneos
        Thread[] clientes = new Thread[5];

        for (int i = 0; i < clientes.length; i++) {

            final int numeroCliente = i + 1;

            clientes[i] = new Thread(() -> {

               // Consultar películas
               String respuesta = Cliente.listarPeliculas();

                // Mostrar respuesta
                System.out.println("Cliente " + numeroCliente
                        + ": " + respuesta);
            });
        }

        // Iniciar clientes
        for (Thread cliente : clientes) {
            cliente.start();
        }

        // Esperar resultados
        for (Thread cliente : clientes) {
            try {
                cliente.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("Prueba de concurrencia finalizada.");
    }
}
