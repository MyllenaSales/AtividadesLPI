package repository;

import java.util.ArrayList;
import java.util.List;

import model.Evento;
import model.Inscricao;
import model.Participante;

public class InscricaoRepo {
    public static List<Inscricao> inscricoes = new ArrayList<>();

    public Inscricao InserirInscricao(Evento evento, Participante participante) {
        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(evento);
        inscricao.setParticipante(participante);
        return inscricao;
    }

}
