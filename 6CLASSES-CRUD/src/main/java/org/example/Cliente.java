package org.example;

public class Cliente {
    private int id;
    private String nome;
    private String cpf;
    private double valorEmCarteira;
    private String produtoTroca;

    public Cliente(String nome, String cpf, double valorEmCarteira) {
        this.nome = nome;
        this.cpf = cpf;
        this.valorEmCarteira = valorEmCarteira;
    }

    public Cliente(int id, String nome, String cpf, double valorEmCarteira, String produtoTroca) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.valorEmCarteira = valorEmCarteira;
        this.produtoTroca = produtoTroca;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public double getValorEmCarteira() { return valorEmCarteira; }
    public void setValorEmCarteira(double valorEmCarteira) { this.valorEmCarteira = valorEmCarteira; }

    public String getProdutoTroca() { return produtoTroca; }
    public void setProdutoTroca(String produtoTroca) { this.produtoTroca = produtoTroca; }

    public String realizarCompra(double valorTotal) {
        if (this.valorEmCarteira >= valorTotal) {
            this.valorEmCarteira -= valorTotal;
            return nome + " realizou a compra de R$ " + valorTotal + ". Saldo restante: R$ " + valorEmCarteira;
        }
        return "Saldo insuficiente para " + nome;
    }

    public String solicitarTroca(String nomeProduto) {
        this.produtoTroca = nomeProduto;
        return "Cliente " + nome + " solicitou a troca do produto: " + nomeProduto;
    }

    public String adicionarSaldo(double valor) {
        this.valorEmCarteira += valor;
        return "Adicionado R$ " + valor + " à carteira de " + nome;
    }
}