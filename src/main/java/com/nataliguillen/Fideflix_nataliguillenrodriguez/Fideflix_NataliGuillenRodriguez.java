package com.nataliguillen.Fideflix_nataliguillenrodriguez;

public class Fideflix_NataliGuillenRodriguez {

    public static void main(String[] args) {

        // Iniciar servidor
        Thread hiloServidor = new Thread(() -> {
            Servidor.iniciarServidor();
        });
        hiloServidor.start();

        // Iniciar interfaz gráfica
        java.awt.EventQueue.invokeLater(() -> {
            VentanaIniciarSesion ventanaLogin = new VentanaIniciarSesion();
            ventanaLogin.setVisible(true);
        });

    }
}
