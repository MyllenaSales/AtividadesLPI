package repository;

import java.util.ArrayList;
import java.util.List;

import model.Participante;

public class ParticipanteRepo {
    public static List<Participante> participantes = new ArrayList<>();

    public void inserirParticipante(Participante participante){
        participante.setId(participantes.size());
        participantes.add(participante);
    }
    public void exibirParticipante(){
        for(Participante p: participantes){
            System.out.println(p.toString());
        }
    }
    public Participante buscarPorNome(String nomeParticipante){
        for(Participante p: participantes){
            if(p.getNome() == nomeParticipante){
                return p;
            }
        }
        return null;
    }

}
