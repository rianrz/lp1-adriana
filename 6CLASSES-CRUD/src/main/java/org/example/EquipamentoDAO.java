package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EquipamentoDAO {

    private final ConexaoDAO conexaoDAO = new ConexaoDAO();

    public boolean inserir(Equipamento equipamento) {
        String sql = "INSERT INTO equipamento (nome, estado, esta_alugado) VALUES (?, ?, ?)";

        try (Connection conn = conexaoDAO.conectaBD();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, equipamento.getNomeEquipamento());
            stmt.setString(2, equipamento.getEstadoConservacao());
            stmt.setBoolean(3, equipamento.isEstaAlugado());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir equipamento: " + e.getMessage());
            return false;
        }
    }

    public List<Equipamento> listarTodos() {
        List<Equipamento> lista = new ArrayList<>();
        String sql = "SELECT id, nome, estado, esta_alugado FROM equipamento";

        try (Connection conn = conexaoDAO.conectaBD();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Equipamento equipamento = new Equipamento(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("estado"),
                        rs.getBoolean("esta_alugado")
                );
                lista.add(equipamento);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar equipamentos: " + e.getMessage());
        }

        return lista;
    }

    public boolean atualizar(Equipamento equipamento) {
        String sql = "UPDATE equipamento SET nome = ?, estado = ?, esta_alugado = ? WHERE id = ?";

        try (Connection conn = conexaoDAO.conectaBD();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, equipamento.getNomeEquipamento());
            stmt.setString(2, equipamento.getEstadoConservacao());
            stmt.setBoolean(3, equipamento.isEstaAlugado());
            stmt.setInt(4, equipamento.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar equipamento: " + e.getMessage());
            return false;
        }
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM equipamento WHERE id = ?";

        try (Connection conn = conexaoDAO.conectaBD();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao excluir equipamento: " + e.getMessage());
            return false;
        }
    }
}