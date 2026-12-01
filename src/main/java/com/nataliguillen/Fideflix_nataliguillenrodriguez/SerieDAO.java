package com.nataliguillen.Fideflix_nataliguillenrodriguez;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SerieDAO {

    //Registrar serie
    public boolean registrar(Serie serie) throws SQLException {
        String sql = "INSERT INTO series (titulo, genero, duracion, clasificacion, numeroTemporadas) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, serie.getTitulo());
            ps.setString(2, serie.getGenero());
            ps.setInt(3, serie.getDuracion());
            ps.setString(4, serie.getClasificacion());
            ps.setInt(5, serie.getNumeroTemporadas());

            return ps.executeUpdate() > 0;
        }
    }

    //Consultar series
    public ArrayList<Serie> listar() throws SQLException {
        ArrayList<Serie> series = new ArrayList<>();
        String sql = "SELECT * FROM series ORDER BY titulo";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Serie serie = new Serie(
                        rs.getString("titulo"),
                        rs.getString("genero"),
                        rs.getInt("duracion"),
                        rs.getString("clasificacion"),
                        rs.getInt("numeroTemporadas")
                );

                serie.setId(rs.getInt("id"));
                series.add(serie);
            }
        }

        return series;
    }

    //Actualizar serie
    public boolean actualizar(Serie serie) throws SQLException {
        String sql = "UPDATE series SET titulo = ?, genero = ?, duracion = ?, clasificacion = ?, numeroTemporadas = ? WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, serie.getTitulo());
            ps.setString(2, serie.getGenero());
            ps.setInt(3, serie.getDuracion());
            ps.setString(4, serie.getClasificacion());
            ps.setInt(5, serie.getNumeroTemporadas());
            ps.setInt(6, serie.getId());

            return ps.executeUpdate() > 0;
        }
    }

    //Eliminar serie
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM series WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
    
}