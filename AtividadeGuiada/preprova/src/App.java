import java.util.Scanner;
import model.Atividade;
import model.Evento;
import model.Participante;
import repository.AtividadeRepo;
import repository.EventoRepo;
import repository.InscricaoRepo;
import repository.ParticipanteRepo;

public class App {
    public static void main(String[] args) throws Exception {
        int i = 0, resposta = 0;
        Scanner input = new Scanner(System.in);
        AtividadeRepo aR = new AtividadeRepo();
        EventoRepo eR = new EventoRepo();
        ParticipanteRepo pR = new ParticipanteRepo();
        InscricaoRepo iR = new InscricaoRepo();
        do {
            System.out.println("==== MENU ====");
            System.out.println(
                    "\n1- Cadastrar Evento\n2- Cadastrar participante\n3- Cadastrar atividade\n4- Inscricao\n5- Listar participantes de X atividade\n6- Sair do sistema\nResposta: ");
            resposta = input.nextInt();

            switch (resposta) {
                case 1:
                    Evento e = new Evento();
                    System.out.println("Nome do evento: ");
                    e.setNome(input.nextLine());
                    input.nextLine();
                    System.out.println("Local: ");
                    e.setLocal(input.nextLine());
                    System.out.println("Capacidade: ");
                    e.setCapacidade(input.nextInt());
                    eR.inserirEvento(e);
                    break;

                case 2:
                    Participante p = new Participante();
                    System.out.println("Nome do participante: ");
                    p.setNome(input.nextLine());
                    input.nextLine();
                    System.out.println("Email: ");
                    p.setEmail(input.nextLine());
                    pR.inserirParticipante(p);
                    break;

                case 3:
                    Atividade a = new Atividade();
                    System.out.println("Nome da atividade: ");
                    a.setNome(input.nextLine());
                    input.nextLine();
                    System.out.println("Capacidade: ");
                    a.setCapacidade(input.nextInt());
                    aR.inserirAtividade(a);
                    break;

                case 4:
                    System.out.println("Informe o nome do evento que deseja se inscrever: ");
                    Evento evento = eR.buscar(input.nextLine());
                    System.out.println("Informe o nome do participante: ");
                    Participante participante = pR.buscarPorNome(input.nextLine());
                    iR.InserirInscricao(evento, participante);

                case 5:
                    System.out.println("Informe o nome da atividade e lhe mostro a lista de participantes dela: ");
                    aR.exibirParticipantes(input.nextLine());
                    break;

                case 6:
                    break;
            }

        } while (i != 6);
     
        //System.out.println(atividade1.getEvento().getNome());
        //for (Participante p : atividade1.getParticipantes()) {
        //    System.out.println(p.getNome());
        //}

        input.close();
    }
}

// veiculo e proprietario e um menu para criar veiculo e proprietario;