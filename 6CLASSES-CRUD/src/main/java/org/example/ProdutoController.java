package org.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;

public class ProdutoController {

    @FXML
    private Button btnEditar;

    @FXML
    private Button btnExcluir;

    @FXML
    private Button btnLimpar;

    @FXML
    private Button btnSalvar;

    @FXML
    private ComboBox<String> cbCategoria;

    @FXML
    private TableColumn<Produto, String> colCategoria;

    @FXML
    private TableColumn<Produto, Integer> colId;

    @FXML
    private TableColumn<Produto, String> colNome;

    @FXML
    private TableColumn<Produto, Double> colPreco;

    @FXML
    private TableView<Produto> tableProdutos;

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtPreco;

    private final ProdutoDAO produtoDAO = new ProdutoDAO();
    private final ObservableList<Produto> listaProdutos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        colPreco.setCellValueFactory(new PropertyValueFactory<>("preco"));

        if (cbCategoria.getItems().isEmpty()) {
            cbCategoria.setItems(FXCollections.observableArrayList(
                    "Geral", "Arte", "Eletrônicos", "Acessórios", "Serviços"
            ));
        }

        if (txtId != null) {
            txtId.setEditable(false);
        }

        tableProdutos.setItems(listaProdutos);
        tableProdutos.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selecionado) -> {
            if (selecionado != null) {
                preencherCampos(selecionado);
            }
        });

        atualizarTabela();
    }

    public void atualizarTabela() {
        listaProdutos.setAll(produtoDAO.listarTodos());
    }

    private void preencherCampos(Produto produto) {
        if (txtId != null) {
            txtId.setText(String.valueOf(produto.getId()));
        }
        txtNome.setText(produto.getNome());
        txtPreco.setText(String.valueOf(produto.getPreco()));
        cbCategoria.setValue(produto.getCategoria());
    }

    private double parsePreco(String texto) {
        return Double.parseDouble(texto.trim().replace(",", "."));
    }

    @FXML
    void handleSalvar(ActionEvent event) {
        String nome = txtNome.getText().trim();
        String categoria = cbCategoria.getValue() != null ? cbCategoria.getValue().trim() : "";
        String precoTexto = txtPreco.getText().trim();

        if (nome.isEmpty() || categoria.isEmpty() || precoTexto.isEmpty()) {
            System.out.println("Preencha nome, categoria e preço.");
            return;
        }

        try {
            double preco = parsePreco(precoTexto);
            Produto produto = new Produto(nome, categoria, preco);

            if (produtoDAO.inserir(produto)) {
                handleLimpar(event);
                atualizarTabela();
            }
        } catch (NumberFormatException e) {
            System.out.println("Preço inválido.");
        }
    }

    @FXML
    void handleEditar(ActionEvent event) {
        Produto selecionado = tableProdutos.getSelectionModel().getSelectedItem();
        String nome = txtNome.getText().trim();
        String categoria = cbCategoria.getValue() != null ? cbCategoria.getValue().trim() : "";
        String precoTexto = txtPreco.getText().trim();

        if (selecionado == null || nome.isEmpty() || categoria.isEmpty() || precoTexto.isEmpty()) {
            System.out.println("Selecione um produto na tabela e preencha os campos para editar.");
            return;
        }

        try {
            double preco = parsePreco(precoTexto);
            selecionado.setNome(nome);
            selecionado.setCategoria(categoria);
            selecionado.setPreco(preco);

            if (produtoDAO.atualizar(selecionado)) {
                handleLimpar(event);
                atualizarTabela();
            }
        } catch (NumberFormatException e) {
            System.out.println("Preço inválido.");
        }
    }

    @FXML
    void handleExcluir(ActionEvent event) {
        Produto selecionado = tableProdutos.getSelectionModel().getSelectedItem();
        int idParaExcluir = -1;

        if (selecionado != null) {
            idParaExcluir = selecionado.getId();
        } else if (txtId != null && !txtId.getText().trim().isEmpty()) {
            try {
                idParaExcluir = Integer.parseInt(txtId.getText().trim());
            } catch (NumberFormatException e) {
                idParaExcluir = -1;
            }
        }

        if (idParaExcluir <= 0) {
            System.out.println("Selecione um produto na tabela para excluir.");
            return;
        }

        if (produtoDAO.excluir(idParaExcluir)) {
            handleLimpar(event);
            atualizarTabela();
        }
    }

    @FXML
    void handleLimpar(ActionEvent event) {
        if (txtId != null) {
            txtId.clear();
        }
        txtNome.clear();
        txtPreco.clear();
        cbCategoria.getSelectionModel().clearSelection();
        cbCategoria.setValue(null);
        tableProdutos.getSelectionModel().clearSelection();
    }

    @FXML
    void Deletar(ActionEvent event) throws IOException {
        Produto selecionado = tableProdutos.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            System.out.println("Selecione um produto na tabela para excluir.");
            return;
        }

        if (produtoDAO.excluir(selecionado.getId())) {
            handleLimpar(event);
            atualizarTabela();
        } else {
            System.out.println("Não foi possível excluir o produto.");
        }
    }

    @FXML
    void Voltar(ActionEvent event) throws IOException {
        javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/org/example/Menu.fxml"));
        javafx.scene.Parent root = loader.load();

        javafx.stage.Stage stage = (javafx.stage.Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.setScene(new javafx.scene.Scene(root));
        stage.show();
    }
}