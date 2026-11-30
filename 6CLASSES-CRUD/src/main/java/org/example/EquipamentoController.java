package org.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;

public class EquipamentoController {

    @FXML
    private CheckBox chk_aluguel;

    @FXML
    private TableColumn<Equipamento, Boolean> colAlugado;

    @FXML
    private TableColumn<Equipamento, String> colEstado;

    @FXML
    private TableColumn<Equipamento, String> colNome;

    @FXML
    private Label lbl_result;

    @FXML
    private TableView<Equipamento> tblEquipamentos;

    @FXML
    private TextField txt_estado;

    @FXML
    private TextField txt_nome;

    private final EquipamentoDAO equipamentoDAO = new EquipamentoDAO();
    private final ObservableList<Equipamento> listaEquipamentos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(new PropertyValueFactory<>("nomeEquipamento"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estadoConservacao"));
        colAlugado.setCellValueFactory(new PropertyValueFactory<>("estaAlugado"));

        tblEquipamentos.setItems(listaEquipamentos);
        atualizarTabela();
    }

    public void atualizarTabela() {
        listaEquipamentos.setAll(equipamentoDAO.listarTodos());
    }

    @FXML
    void cadastrarEquipamento(ActionEvent event) {
        String nome = txt_nome.getText().trim();
        String estado = txt_estado.getText().trim();

        if (nome.isEmpty() || estado.isEmpty()) {
            lbl_result.setText("Preencha o nome e o estado do equipamento.");
            return;
        }

        Equipamento equipamento = new Equipamento(nome, estado);
        if (chk_aluguel != null) {
            equipamento.setEstaAlugado(chk_aluguel.isSelected());
        }

        if (equipamentoDAO.inserir(equipamento)) {
            lbl_result.setText("Equipamento salvo com sucesso!");
            txt_nome.clear();
            txt_estado.clear();
            if (chk_aluguel != null) {
                chk_aluguel.setSelected(false);
            }
            atualizarTabela();
        } else {
            lbl_result.setText("Não foi possível salvar o equipamento.");
        }
    }

    @FXML
    void alugar(ActionEvent event) {
        Equipamento selecionado = tblEquipamentos.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um equipamento na tabela.");
            return;
        }

        String msg = selecionado.realizarAluguel();
        equipamentoDAO.atualizar(selecionado);
        lbl_result.setText(msg);
        atualizarTabela();
    }

    @FXML
    void devolu(ActionEvent event) {
        Equipamento selecionado = tblEquipamentos.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um equipamento na tabela.");
            return;
        }

        String msg = selecionado.realizarDevolucao();
        equipamentoDAO.atualizar(selecionado);
        lbl_result.setText(msg);
        atualizarTabela();
    }

    @FXML
    void inspecionar(ActionEvent event) {
        Equipamento selecionado = tblEquipamentos.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um equipamento na tabela.");
            return;
        }
        lbl_result.setText(selecionado.inspecionar());
    }

    @FXML
    void Deletar(ActionEvent event) throws IOException {
        Equipamento selecionado = tblEquipamentos.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um equipamento na tabela para excluir.");
            return;
        }

        if (equipamentoDAO.excluir(selecionado.getId())) {
            lbl_result.setText("Equipamento '" + selecionado.getNomeEquipamento() + "' removido com sucesso!");
            atualizarTabela();
        } else {
            lbl_result.setText("Não foi possível excluir o equipamento.");
        }
    }

    @FXML
    void Voltar(ActionEvent event) throws IOException {
        App.setRoot("Menu");
    }
}