package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ArtistaDAO {

    private final ConexaoDAO conexaoDAO = new ConexaoDAO();

    public boolean inserir(Artista artista) {
        String sql = "INSERT INTO artista (nome, experiencia, total_artes) VALUES (?, ?, ?)";

        try (Connection conn = conexaoDAO.conectaBD();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, artista.getNome());
            stmt.setString(2, artista.getNivelHabilidade());
            stmt.setInt(3, artista.getTotalEsbocosFeitos());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir artista: " + e.getMessage());
            return false;
        }
    }

    public List<Artista> listarTodos() {
        List<Artista> lista = new ArrayList<>();
        String sql = "SELECT id, nome, experiencia, total_artes FROM artista";

        try (Connection conn = conexaoDAO.conectaBD();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Artista artista = new Artista(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("experiencia"),
                        rs.getInt("total_artes")
                );
                lista.add(artista);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar artistas: " + e.getMessage());
        }

        return lista;
    }

    public boolean atualizar(Artista artista) {
        String sql = "UPDATE artista SET nome = ?, experiencia = ?, total_artes = ? WHERE id = ?";

        try (Connection conn = conexaoDAO.conectaBD();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, artista.getNome());
            stmt.setString(2, artista.getNivelHabilidade());
            stmt.setInt(3, artista.getTotalEsbocosFeitos());
            stmt.setInt(4, artista.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar artista: " + e.getMessage());
            return false;
        }
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM artista WHERE id = ?";

        try (Connection conn = conexaoDAO.conectaBD();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao excluir artista: " + e.getMessage());
            return false;
        }
    }
}