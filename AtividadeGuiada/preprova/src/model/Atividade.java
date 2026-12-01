package model;

import java.util.ArrayList;
import java.util.List;

public class Atividade {

    private int id;
    private String nome;
    private int capacidade;
    private Evento evento;
    private List<Participante> participantes;
    public Atividade(String nome, int capacidade, Evento evento) {
        this.nome = nome;
        this.capacidade = capacidade;
        this.evento = evento;
        this.participantes = new ArrayList<>();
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
    public int getCapacidade() {
        return capacidade;
    }
    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }
    public Evento getEvento() {
        return evento;
    }
    public Atividade() {
    }
    public void setEvento(Evento evento) {
        this.evento = evento;
    }
    @Override
    public String toString() {
        return "Atividade [id=" + id + ", nome=" + nome + ", capacidade=" + capacidade + ", evento=" + evento
                + ", participantes=" + participantes + "]";
    }
    public List<Participante> getParticipantes() {
        return participantes;
    }
    public void inscrever(Participante participantes) {
        this.participantes.add(participantes);
    }
}
