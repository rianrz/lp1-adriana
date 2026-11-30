package org.example;

public class Curador {
    private int id;
    private String nome;
    private String especialidade;
    private int anosExperiencia;
    private String nomeObra;
    private int qtdPessoasMuseu;

    public Curador(String nome, String especialidade, int anosExperiencia) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.anosExperiencia = anosExperiencia;
        this.qtdPessoasMuseu = 0;
    }

    public Curador(int id, String nome, String especialidade, int anosExperiencia, String nomeObra, int qtdPessoasMuseu) {
        this.id = id;
        this.nome = nome;
        this.especialidade = especialidade;
        this.anosExperiencia = anosExperiencia;
        this.nomeObra = nomeObra;
        this.qtdPessoasMuseu = qtdPessoasMuseu;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }

    public int getAnosExperiencia() { return anosExperiencia; }
    public void setAnosExperiencia(int anosExperiencia) { this.anosExperiencia = anosExperiencia; }

    public String getNomeObra() { return nomeObra; }
    public void setNomeObra(String nomeObra) { this.nomeObra = nomeObra; }

    public int getQtdPessoasMuseu() { return qtdPessoasMuseu; }
    public void setQtdPessoasMuseu(int qtdPessoasMuseu) { this.qtdPessoasMuseu = qtdPessoasMuseu; }

    public String catalogarObra(String nomeObra) {
        this.nomeObra = nomeObra;
        return "O curador " + nome + " catalogou a obra: " + nomeObra;
    }

    public String aprovarObra() {
        return "Peça inspecionada e aprovada pelo especialista em " + especialidade + " (" + nome + ").";
    }

    public String guiar(int quantidadePessoas) {
        this.qtdPessoasMuseu = quantidadePessoas;
        return nome + " está guiando uma visita para " + quantidadePessoas + " pessoas.";
    }
}