import java.util.Scanner;
import controller.*;
import model.*;

public class App {
    public static void main(String[] args) throws Exception {

        FuncionarioController metodos = new FuncionarioController();
        Scanner input = new Scanner(System.in);
        int i = 0;
        do {
            System.out.println("Digite\n 1-cadastrar funcionário\n2-listar funcionarios\n3-buscar funcionario por matricula\n4- media salarial\n5- funcionario com maior salario\n6-sair do sistema: ");
            i = input.nextInt();
            input.nextLine();
            switch (i) {
                case 1:
                    System.out.println("Digite o nome: ");
                    String nome = input.nextLine();
                    System.out.println("Matricula");
                    int matricula = input.nextInt();
                    System.out.println("Salario: ");
                    double salario = input.nextDouble();
                    Funcionario f = new Funcionario(matricula, nome, salario);
                    metodos.adicionar(f);
                    break;

                case 2:
                    metodos.listar();
                    break;

                case 3:
                    System.out.println("digite uma matricula e receba as informações do funcionário correspondente:");
                    int matricula1 = input.nextInt();
                    metodos.buscarPorMatricula(matricula1);
                    break;
                case 4:
                    metodos.mediaSalarial();
                    break;
                case 5:
                    metodos.maiorSalario();
                    break;
                case 6:
                    break;

                default:
                    System.out.println("número inválido, try again bro!");
            }
        } while (i != 6);
        input.close();
    }
}
