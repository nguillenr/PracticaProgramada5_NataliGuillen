package com.nataliguillen.Fideflix_nataliguillenrodriguez;
import java.io.Serializable;

public class Usuario implements Comparable<Usuario>, Serializable {
    
    private static final long serialVersionUID = 1L;
    
    //Atributos
    private String nombreUsuario;
    private String correo;
    private String contrasena;
    
    //Constructor
    public Usuario(String nombreUsuario, String correo) {
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
    }
    
    //Constructor para registrar usuarios con contraseña
    public Usuario(String nombreUsuario, String correo, String contrasena) {
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
        this.contrasena = contrasena;
    }

    //Getters y Setters
    public String getNombreUsuario() {
        return nombreUsuario;
    }
    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    //Getter y Setter de la contraseña
    public String getContrasena() {
        return contrasena;
    }
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
    
    //Método estático para iniciar sesión
    public static void iniciarSesion(Usuario usuario) {
        System.out.println("¡Bienvenido " + usuario.getNombreUsuario() + "!");
    }
    
    //Método para comparar usuarios por nombre
@Override
public int compareTo(Usuario otroUsuario) {
    return this.nombreUsuario.compareTo(otroUsuario.nombreUsuario);
}
      
}
