package com.nataliguillen.Fideflix_nataliguillenrodriguez;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DocumentalDAO {

    //Registrar documental
    public boolean registrar(Documental documental) throws SQLException {
        String sql = "INSERT INTO documentales (titulo, genero, duracion, clasificacion, tema) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, documental.getTitulo());
            ps.setString(2, documental.getGenero());
            ps.setInt(3, documental.getDuracion());
            ps.setString(4, documental.getClasificacion());
            ps.setString(5, documental.getTema());

            return ps.executeUpdate() > 0;
        }
    }

    //Consultar documentales
    public ArrayList<Documental> listar() throws SQLException {
        ArrayList<Documental> documentales = new ArrayList<>();
        String sql = "SELECT * FROM documentales ORDER BY titulo";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Documental documental = new Documental(
                        rs.getString("titulo"),
                        rs.getString("genero"),
                        rs.getInt("duracion"),
                        rs.getString("clasificacion"),
                        rs.getString("tema")
                );

                documental.setId(rs.getInt("id"));
                documentales.add(documental);
            }
        }

        return documentales;
    }

    //Actualizar documental
    public boolean actualizar(Documental documental) throws SQLException {
        String sql = "UPDATE documentales SET titulo = ?, genero = ?, duracion = ?, clasificacion = ?, tema = ? WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, documental.getTitulo());
            ps.setString(2, documental.getGenero());
            ps.setInt(3, documental.getDuracion());
            ps.setString(4, documental.getClasificacion());
            ps.setString(5, documental.getTema());
            ps.setInt(6, documental.getId());

            return ps.executeUpdate() > 0;
        }
    }

    //Eliminar documental
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM documentales WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
    
}