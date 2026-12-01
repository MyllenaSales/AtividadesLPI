package repository;

import java.util.ArrayList;
import java.util.List;

import model.Atividade;
import model.Participante;

public class AtividadeRepo {

    static List<Atividade> atividades = new ArrayList<>();
    static List<Participante> participantesAtividade = new ArrayList<>();

    public void inserirAtividade(Atividade atividade) {
        atividade.setId(atividades.size());
        atividades.add(atividade);
    }

    public void inserirParticipante(Participante participante) {
        participantesAtividade.add(participante);
    }

    public void exibirAtividade() {
        for (Atividade a : atividades) {
            System.out.println(a.toString());
        }
    }

    public void exibirParticipantes(String nomeAtividade) {
        for (Atividade a : atividades) {
            if (a.getNome() == nomeAtividade) {
                System.out.println(a.toString());

            }else{
                System.out.println("att nao encontrada");
            }
        }
    }

}
