package model;

public class Evento {
    private int id; //1,2
    private String nome; //ifba tech week
    private String local; //ifba /uneb
    private int capacidade; //100
    public Evento(String nome, String local, int capacidade) {
        this.nome = nome;
        this.local = local;
        this.capacidade = capacidade;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getLocal() {
        return local;
    }
    public void setLocal(String local) {
        this.local = local;
    }
    public Evento() {
    }
    public int getCapacidade() {
        return capacidade;
    }
    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }
    @Override
    public String toString() {
        return "Evento [id=" + id + ", nome=" + nome + ", local=" + local + ", capacidade=" + capacidade + "]";
    }

}
