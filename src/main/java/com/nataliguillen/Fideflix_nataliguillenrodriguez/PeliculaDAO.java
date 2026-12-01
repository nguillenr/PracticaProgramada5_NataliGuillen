package com.nataliguillen.Fideflix_nataliguillenrodriguez;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PeliculaDAO {

    //Registrar película
    public boolean registrar(Pelicula pelicula) throws SQLException {
        String sql = "INSERT INTO peliculas (titulo, genero, duracion, clasificacion, director) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, pelicula.getTitulo());
            ps.setString(2, pelicula.getGenero());
            ps.setInt(3, pelicula.getDuracion());
            ps.setString(4, pelicula.getClasificacion());
            ps.setString(5, pelicula.getDirector());

            return ps.executeUpdate() > 0;
        }
    }

    //Consultar películas
    public ArrayList<Pelicula> listar() throws SQLException {
        ArrayList<Pelicula> peliculas = new ArrayList<>();
        String sql = "SELECT * FROM peliculas ORDER BY titulo";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pelicula pelicula = new Pelicula(
                        rs.getString("titulo"),
                        rs.getString("genero"),
                        rs.getInt("duracion"),
                        rs.getString("clasificacion"),
                        rs.getString("director")
                );

                pelicula.setId(rs.getInt("id"));
                peliculas.add(pelicula);
            }
        }

        return peliculas;
    }

    //Actualizar película
    public boolean actualizar(Pelicula pelicula) throws SQLException {
        String sql = "UPDATE peliculas SET titulo = ?, genero = ?, duracion = ?, clasificacion = ?, director = ? WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, pelicula.getTitulo());
            ps.setString(2, pelicula.getGenero());
            ps.setInt(3, pelicula.getDuracion());
            ps.setString(4, pelicula.getClasificacion());
            ps.setString(5, pelicula.getDirector());
            ps.setInt(6, pelicula.getId());

            return ps.executeUpdate() > 0;
        }
    }

    //Eliminar película
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM peliculas WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
    
}