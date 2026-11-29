package org.example;

// --- CLASSE 2: ARTISTA ---
public class Artista {
    private int id;
    private String nome;
    private String nivel;
    private int totalArte;

    public Artista(String nome, String nivel, int totalArte) {
        this.nome = nome;
        this.nivel = nivel;
        this.totalArte = totalArte;
    }

    public Artista(int id, String nome, String nivel, int totalArte) {
        this.id = id;
        this.nome = nome;
        this.nivel = nivel;
        this.totalArte = totalArte;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getNivelHabilidade() { return nivel; }
    public void setNivelHabilidade(String nivel) { this.nivel = nivel; }
    public int getTotalEsbocosFeitos() { return totalArte; }

    public String praticar() {
        this.totalArte++;
        return("O artista " + nome + " concluiu mais um estudo de cabelo! Total de esboços: " + totalArte);
    }

    public String salvarPortifolio() {
        return("Novo estudo de anime adicionado ao portfólio de " + nome + " (" + nivel + ").");
    }

    public String pedirFeedback() {
        return(nome + " enviou seus esboços de cabelo para revisão do instrutor.");
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}