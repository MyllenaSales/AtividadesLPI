package repository;

import java.util.ArrayList;
import java.util.List;

import model.Evento;

public class EventoRepo {

    public static List<Evento> eventos = new ArrayList<>();

    public void inserirEvento(Evento evento){
        evento.setId(eventos.size());
        eventos.add(evento);
    }
    public void exibir(){
        for(Evento v: eventos){
            System.out.println(v.toString());
        }
    }
    public Evento buscar (String nomeEvento){
        for(Evento e: eventos){
            if(e.getNome()== nomeEvento){
                return e;
            }
        }
        return null;
    }

}
