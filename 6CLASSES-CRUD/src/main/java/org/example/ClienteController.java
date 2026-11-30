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

public class ClienteController {

    @FXML
    private TableColumn<Cliente, String> colCpf;

    @FXML
    private TableColumn<Cliente, String> colNome;

    @FXML
    private TableColumn<Cliente, String> colProduto;

    @FXML
    private TableColumn<Cliente, Double> colSaldo;

    @FXML
    private TableView<Cliente> tblClientes;

    @FXML
    private TextField txt_cpf;

    @FXML
    private TextField txt_nome;

    @FXML
    private TextField txt_produto;

    @FXML
    private Label txt_result;

    @FXML
    private TextField txt_saldo;

    @FXML
    private TextField txt_soma;

    @FXML
    private TextField txt_valor;

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));
        colSaldo.setCellValueFactory(new PropertyValueFactory<>("valorEmCarteira"));
        colProduto.setCellValueFactory(new PropertyValueFactory<>("produtoTroca"));

        tblClientes.setItems(listaClientes);
        atualizarTabela();
    }

    public void atualizarTabela() {
        listaClientes.setAll(clienteDAO.listarTodos());
    }

    private double parseValor(String texto) {
        return Double.parseDouble(texto.trim().replace(",", "."));
    }

    @FXML
    void cadastraCliente(ActionEvent event) {
        String nome = txt_nome.getText().trim();
        String cpf = txt_cpf.getText().trim();
        String saldoTexto = txt_saldo.getText().trim();

        if (nome.isEmpty() || cpf.isEmpty() || saldoTexto.isEmpty()) {
            txt_result.setText("Preencha nome, CPF e saldo inicial.");
            return;
        }

        try {
            double saldo = parseValor(saldoTexto);
            Cliente cliente = new Cliente(nome, cpf, saldo);

            if (clienteDAO.inserir(cliente)) {
                txt_result.setText("Cliente cadastrado com sucesso!");
                txt_nome.clear();
                txt_cpf.clear();
                txt_saldo.clear();
                atualizarTabela();
            } else {
                txt_result.setText("Não foi possível cadastrar (verifique se o CPF já existe).");
            }
        } catch (NumberFormatException e) {
            txt_result.setText("Digite um valor numérico válido para o saldo.");
        }
    }

    @FXML
    void adicionaCliente(ActionEvent event) {
        Cliente selecionado = tblClientes.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            txt_result.setText("Selecione um cliente na tabela.");
            return;
        }

        try {
            double valorAdd = parseValor(txt_soma.getText());
            String msg = selecionado.adicionarSaldo(valorAdd);
            clienteDAO.atualizar(selecionado);
            txt_result.setText(msg);
            txt_soma.clear();
            atualizarTabela();
        } catch (NumberFormatException e) {
            txt_result.setText("Digite um valor válido em txt_soma para adicionar.");
        }
    }

    @FXML
    void comprarCliente(ActionEvent event) {
        Cliente selecionado = tblClientes.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            txt_result.setText("Selecione um cliente na tabela.");
            return;
        }

        try {
            double valorCompra = parseValor(txt_valor.getText());
            String msg = selecionado.realizarCompra(valorCompra);
            clienteDAO.atualizar(selecionado);
            txt_result.setText(msg);
            txt_valor.clear();
            atualizarTabela();
        } catch (NumberFormatException e) {
            txt_result.setText("Digite um valor válido em txt_valor para comprar.");
        }
    }

    @FXML
    void trocarCliente(ActionEvent event) {
        Cliente selecionado = tblClientes.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            txt_result.setText("Selecione um cliente na tabela.");
            return;
        }

        String produto = txt_produto.getText().trim();
        if (produto.isEmpty()) {
            txt_result.setText("Informe o nome do produto para troca.");
            return;
        }

        String msg = selecionado.solicitarTroca(produto);
        clienteDAO.atualizar(selecionado);
        txt_result.setText(msg);
        txt_produto.clear();
        atualizarTabela();
    }

    @FXML
    void Deletar(ActionEvent event) throws IOException {
        Cliente selecionado = tblClientes.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            txt_result.setText("Selecione um cliente na tabela para excluir.");
            return;
        }

        if (clienteDAO.excluir(selecionado.getId())) {
            txt_result.setText("Cliente '" + selecionado.getNome() + "' removido com sucesso!");
            atualizarTabela();
        } else {
            txt_result.setText("Não foi possível excluir o cliente.");
        }
    }

    @FXML
    void Voltar(ActionEvent event) throws IOException {
        App.setRoot("Menu");
    }
}