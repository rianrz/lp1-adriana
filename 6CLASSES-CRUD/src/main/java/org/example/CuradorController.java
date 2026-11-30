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

public class CuradorController {

    @FXML
    private TableColumn<Curador, Integer> colAnos;

    @FXML
    private TableColumn<Curador, String> colCurador;

    @FXML
    private TableColumn<Curador, String> colEspecialidade;

    @FXML
    private TableColumn<Curador, String> colObra;

    @FXML
    private TableColumn<Curador, Integer> colQtd;

    @FXML
    private Label lbl_result;

    @FXML
    private TableView<Curador> tblCuradores;

    @FXML
    private TextField txt_anos;

    @FXML
    private TextField txt_especialidade;

    @FXML
    private TextField txt_nome;

    @FXML
    private TextField txt_obra;

    @FXML
    private TextField txt_qtd;

    private final CuradorDAO curadorDAO = new CuradorDAO();
    private final ObservableList<Curador> listaCuradores = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCurador.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colEspecialidade.setCellValueFactory(new PropertyValueFactory<>("especialidade"));
        colAnos.setCellValueFactory(new PropertyValueFactory<>("anosExperiencia"));
        colObra.setCellValueFactory(new PropertyValueFactory<>("nomeObra"));
        colQtd.setCellValueFactory(new PropertyValueFactory<>("qtdPessoasMuseu"));

        tblCuradores.setItems(listaCuradores);
        atualizarTabela();
    }

    public void atualizarTabela() {
        listaCuradores.setAll(curadorDAO.listarTodos());
    }

    @FXML
    void cadastrarCurador(ActionEvent event) {
        String nome = txt_nome.getText().trim();
        String especialidade = txt_especialidade.getText().trim();
        String anosTexto = txt_anos.getText().trim();

        if (nome.isEmpty() || especialidade.isEmpty() || anosTexto.isEmpty()) {
            lbl_result.setText("Preencha nome, especialidade e anos de experiência.");
            return;
        }

        try {
            int anos = Integer.parseInt(anosTexto);
            Curador curador = new Curador(nome, especialidade, anos);

            if (!txt_obra.getText().trim().isEmpty()) {
                curador.setNomeObra(txt_obra.getText().trim());
            }
            if (!txt_qtd.getText().trim().isEmpty()) {
                curador.setQtdPessoasMuseu(Integer.parseInt(txt_qtd.getText().trim()));
            }

            if (curadorDAO.inserir(curador)) {
                lbl_result.setText("Curador salvo com sucesso!");
                txt_nome.clear();
                txt_especialidade.clear();
                txt_anos.clear();
                txt_obra.clear();
                txt_qtd.clear();
                atualizarTabela();
            } else {
                lbl_result.setText("Não foi possível salvar o curador.");
            }
        } catch (NumberFormatException e) {
            lbl_result.setText("Anos de experiência e quantidade devem ser números inteiros.");
        }
    }

    @FXML
    void cataloga(ActionEvent event) {
        Curador selecionado = tblCuradores.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um curador na tabela.");
            return;
        }

        String obra = txt_obra.getText().trim();
        if (obra.isEmpty()) {
            lbl_result.setText("Digite o nome da obra para catalogar.");
            return;
        }

        String msg = selecionado.catalogarObra(obra);
        curadorDAO.atualizar(selecionado);
        lbl_result.setText(msg);
        txt_obra.clear();
        atualizarTabela();
    }

    @FXML
    void aprova(ActionEvent event) {
        Curador selecionado = tblCuradores.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um curador na tabela.");
            return;
        }
        lbl_result.setText(selecionado.aprovarObra());
    }

    @FXML
    void guiar(ActionEvent event) {
        Curador selecionado = tblCuradores.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um curador na tabela.");
            return;
        }

        try {
            int qtd = Integer.parseInt(txt_qtd.getText().trim());
            String msg = selecionado.guiar(qtd);
            curadorDAO.atualizar(selecionado);
            lbl_result.setText(msg);
            txt_qtd.clear();
            atualizarTabela();
        } catch (NumberFormatException e) {
            lbl_result.setText("Digite uma quantidade válida em txt_qtd.");
        }
    }

    @FXML
    void Deletar(ActionEvent event) throws IOException {
        Curador selecionado = tblCuradores.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um curador na tabela para excluir.");
            return;
        }

        if (curadorDAO.excluir(selecionado.getId())) {
            lbl_result.setText("Curador '" + selecionado.getNome() + "' removido com sucesso!");
            atualizarTabela();
        } else {
            lbl_result.setText("Não foi possível excluir o curador.");
        }
    }

    @FXML
    void Voltar(ActionEvent event) throws IOException {
        App.setRoot("Menu");
    }
}