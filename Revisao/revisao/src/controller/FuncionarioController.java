package controller;

import java.util.ArrayList;
import java.util.List;
import model.Funcionario;

public class FuncionarioController {

    private List<Funcionario> funcionarios = new ArrayList<>();

    public Funcionario adicionar(Funcionario funcionario) {
        funcionarios.add(funcionario);
        return funcionario;
    }

    public void listar() {
        if (funcionarios.isEmpty()) {
            System.out.println("Nao tem funcionarios cadastrados");
        } else {
            for (Funcionario f : funcionarios) {
                System.out.println(f.toString());
            }
        }
    }

    public void buscarPorMatricula(int matricula) {
        if (funcionarios.isEmpty()) {
            System.out.println("nao tem funcionarios cadastrados");
        } else {
            boolean encontrou = false;
            for (Funcionario f : funcionarios) {
                if (f.getMatricula() == matricula) {
                    System.out.println(f.toString());
                    encontrou = true;
                    break;
                }
            }
            if (!encontrou) {
                System.out.println("usuário não encontrado!");
            }
        }
    }

    public void mediaSalarial() {
        if (funcionarios.isEmpty()) {
            System.out.println("nao tem funcionarios cadastrados");
        } else {
            double soma = 0;
            for (Funcionario f : funcionarios) {
                soma = soma + f.getSalario();
            }
            System.out.println("Media salarial: " + (soma / funcionarios.size()));
        }
    }

    public void maiorSalario() {
        if (funcionarios.isEmpty()) {
            System.out.println("nao tem funcionarios cadastrados");

        } else {
            Funcionario maior = funcionarios.get(0);
            for (Funcionario f : funcionarios) {
                if (f.getSalario() > maior.getSalario()) {
                    maior = f;
                }
            }
            System.out.println("o maior salario é de " + maior.getNome() + ", equivalente a R$" + maior.getSalario());
        }
    }

}
