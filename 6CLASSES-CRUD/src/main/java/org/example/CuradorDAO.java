package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CuradorDAO {

    private final ConexaoDAO conexaoDAO = new ConexaoDAO();

    public boolean inserir(Curador curador) {
        String sql = "INSERT INTO curador (nome, especialidade, anos_experiencia, nome_obra, qtd_pessoas_museu) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = conexaoDAO.conectaBD();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, curador.getNome());
            stmt.setString(2, curador.getEspecialidade());
            stmt.setInt(3, curador.getAnosExperiencia());
            stmt.setString(4, curador.getNomeObra());
            stmt.setInt(5, curador.getQtdPessoasMuseu());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir curador: " + e.getMessage());
            return false;
        }
    }

    public List<Curador> listarTodos() {
        List<Curador> lista = new ArrayList<>();
        String sql = "SELECT id, nome, especialidade, anos_experiencia, nome_obra, qtd_pessoas_museu FROM curador";

        try (Connection conn = conexaoDAO.conectaBD();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Curador curador = new Curador(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("especialidade"),
                        rs.getInt("anos_experiencia"),
                        rs.getString("nome_obra"),
                        rs.getInt("qtd_pessoas_museu")
                );
                lista.add(curador);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar curadores: " + e.getMessage());
        }

        return lista;
    }

    public boolean atualizar(Curador curador) {
        String sql = "UPDATE curador SET nome = ?, especialidade = ?, anos_experiencia = ?, nome_obra = ?, qtd_pessoas_museu = ? WHERE id = ?";

        try (Connection conn = conexaoDAO.conectaBD();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, curador.getNome());
            stmt.setString(2, curador.getEspecialidade());
            stmt.setInt(3, curador.getAnosExperiencia());
            stmt.setString(4, curador.getNomeObra());
            stmt.setInt(5, curador.getQtdPessoasMuseu());
            stmt.setInt(6, curador.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar curador: " + e.getMessage());
            return false;
        }
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM curador WHERE id = ?";

        try (Connection conn = conexaoDAO.conectaBD();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao excluir curador: " + e.getMessage());
            return false;
        }
    }
}