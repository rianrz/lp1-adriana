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

public class ArtistaController {

    @FXML
    private TableColumn<Artista, String> colExperiencia;

    @FXML
    private TableColumn<Artista, String> colNome;

    @FXML
    private TableColumn<Artista, Integer> colTotalArtes;

    @FXML
    private Label lbl_result;

    @FXML
    private TableView<Artista> tblArtistas;

    @FXML
    private TextField txt_arte;

    @FXML
    private TextField txt_experiencia;

    @FXML
    private TextField txt_nome;

    private final ArtistaDAO artistaDAO = new ArtistaDAO();
    private final ObservableList<Artista> listaArtistas = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colExperiencia.setCellValueFactory(new PropertyValueFactory<>("nivelHabilidade"));
        colTotalArtes.setCellValueFactory(new PropertyValueFactory<>("totalEsbocosFeitos"));

        tblArtistas.setItems(listaArtistas);
        atualizarTabela();
    }

    public void atualizarTabela() {
        listaArtistas.setAll(artistaDAO.listarTodos());
    }

    @FXML
    void Salvar(ActionEvent event) {
        String nome = txt_nome.getText().trim();
        String experiencia = txt_experiencia.getText().trim();
        String arteTexto = txt_arte.getText().trim();

        if (nome.isEmpty() || experiencia.isEmpty() || arteTexto.isEmpty()) {
            lbl_result.setText("Preencha nome, experiência e total de artes.");
            return;
        }

        try {
            int totalArtes = Integer.parseInt(arteTexto);
            Artista artista = new Artista(nome, experiencia, totalArtes);

            if (artistaDAO.inserir(artista)) {
                lbl_result.setText("Artista salvo com sucesso!");
                txt_nome.clear();
                txt_experiencia.clear();
                txt_arte.clear();
                atualizarTabela();
            } else {
                lbl_result.setText("Não foi possível salvar o artista.");
            }
        } catch (NumberFormatException e) {
            lbl_result.setText("Total de artes deve ser um número inteiro.");
        }
    }

    @FXML
    void Praticar(ActionEvent event) {
        Artista selecionado = tblArtistas.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um artista na tabela.");
            return;
        }

        String msg = selecionado.praticar();
        artistaDAO.atualizar(selecionado);
        lbl_result.setText(msg);
        atualizarTabela();
    }

    @FXML
    void Pedir(ActionEvent event) {
        Artista selecionado = tblArtistas.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            lbl_result.setText("Selecione um artista na tabela.");
            return;
        }
        lbl_result.setText(selecionado.pedirFeedback());
    }

    @FXML
    void Deletar(ActionEvent event) throws IOException {
        Artista selecionado = tblArtistas.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            lbl_result.setText("Selecione um artista na tabela para excluir.");
            return;
        }

        if (artistaDAO.excluir(selecionado.getId())) {
            lbl_result.setText("Artista '" + selecionado.getNome() + "' removido com sucesso!");
            atualizarTabela();
        } else {
            lbl_result.setText("Não foi possível excluir o artista.");
        }
    }

    @FXML
    void Voltar(ActionEvent event) throws IOException {
        App.setRoot("Menu");
    }
}