package model;
public class Funcionario {

    private int matricula;
    private String nome;
    private double salario;

    public Funcionario() {
    }

    public Funcionario(int matricula, String nome, double salario) {
        setMatricula(matricula);
        setNome(nome);
        setSalario(salario);
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "Funcionario [matricula=" + matricula + ", nome=" + nome + ", salario=" + salario + "]";
    }

}
