package com.nataliguillen.Fideflix_nataliguillenrodriguez;
import java.util.ArrayList;

public abstract class Audiovisual {

    //Atributos 
    private int id;
    private String titulo;
    private String genero;
    private int duracion; //Duración en minutos
    private String clasificacion;
    private static ArrayList<String> comentarios = new ArrayList<>();

    //Constructor 
    public Audiovisual(String titulo, String genero, int duracion, String clasificacion) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.clasificacion = clasificacion;
    }

    //Método para agregar comentarios
    public static void agregarComentario(String comentario) {
        comentarios.add(comentario);
    }

    public static ArrayList<String> getComentarios() {
        return comentarios;
    }

    //Getters y Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
    public int getDuracion() {
        return duracion;
    }
    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    public String getClasificacion() {
        return clasificacion;
    }
    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

}