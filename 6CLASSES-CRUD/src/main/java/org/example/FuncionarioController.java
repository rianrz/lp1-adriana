package org.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;

public class FuncionarioController {

    @FXML
    private TableColumn<Funcionario, Integer> colAno;

    @FXML
    private TableColumn<Funcionario, String> colCargo;

    @FXML
    private TableColumn<Funcionario, String> colNome;

    @FXML
    private Label lbl_result;

    @FXML
    private TableView<Funcionario> tblFuncionarios;

    @FXML
    private TextField txt_ano;

    @FXML
    private TextField txt_cargo;

    @FXML
    private TextField txt_nome;

    private final FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
    private final ObservableList<Funcionario> listaFuncionarios = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colCargo.setCellValueFactory(new PropertyValueFactory<>("cargo"));
        colAno.setCellValueFactory(new PropertyValueFactory<>("anoInicio"));

        tblFuncionarios.setItems(listaFuncionarios);
        atualizarTabela();
    }

    public void atualizarTabela() {
        listaFuncionarios.setAll(funcionarioDAO.listarTodos());
    }

    @FXML
    void cadastrarFuncionario(ActionEvent event) {
        String nome = txt_nome.getText().trim();
        String cargo = txt_cargo.getText().trim();
        String anoTexto = txt_ano.getText().trim();

        if (nome.isEmpty() || cargo.isEmpty() || anoTexto.isEmpty()) {
            lbl_result.setText("Preencha nome, cargo e ano de início.");
            return;
        }

        try {
            int anoInicio = Integer.parseInt(anoTexto);
            Funcionario funcionario = new Funcionario(nome, cargo, anoInicio);

            if (funcionarioDAO.inserir(funcionario)) {
                lbl_result.setText("Funcionário salvo com sucesso!");
                txt_nome.clear();
                txt_cargo.clear();
                txt_ano.clear();
                atualizarTabela();
            } else {
                lbl_result.setText("Não foi possível salvar o funcionário.");
            }
        } catch (NumberFormatException e) {
            lbl_result.setText("Ano de início deve ser um número inteiro.");
        }
    }

    @FXML
    void registra(ActionEvent event) {
        Funcionario selecionado = tblFuncionarios.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um funcionário na tabela.");
            return;
        }

        try {
            double valor = Double.parseDouble(lbl_result.getText().isEmpty() ? "0" : "0");
            // Se tiver um campo específico para valor da venda no FXML, leia ele aqui (ex: txt_valor)
            lbl_result.setText(selecionado.registrarVenda(valor));
        } catch (NumberFormatException e) {
            lbl_result.setText("Valor inválido para registrar venda.");
        }
    }

    @FXML
    void solicitar(ActionEvent event) {
        Funcionario selecionado = tblFuncionarios.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um funcionário na tabela.");
            return;
        }
        lbl_result.setText(selecionado.solicitarAumento(10.0));
    }

    @FXML
    void ponto(ActionEvent event) {
        Funcionario selecionado = tblFuncionarios.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um funcionário na tabela.");
            return;
        }
        lbl_result.setText(selecionado.baterPonto());
    }

    @FXML
    void Deletar(ActionEvent event) throws IOException {
        Funcionario selecionado = tblFuncionarios.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um funcionário na tabela para excluir.");
            return;
        }

        if (funcionarioDAO.excluir(selecionado.getId())) {
            lbl_result.setText("Funcionário '" + selecionado.getNome() + "' removido com sucesso!");
            atualizarTabela();
        } else {
            lbl_result.setText("Não foi possível excluir o funcionário.");
        }
    }

    @FXML
    void Voltar(ActionEvent event) {
        // Lógica para voltar ao menu principal
    }
}