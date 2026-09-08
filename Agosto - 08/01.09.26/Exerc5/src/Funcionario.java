public class Funcionario {

    String identificacao;
    String nome;
    String sobrenome;
    double salario;

    public double salarioAnual() {
        return salario * 12;
    }

    public String nomeCompleto() {
        return nome + " " + sobrenome;
    }

    public void aumentarSalario(double percentual) {
        salario = salario + (salario * percentual / 100);
    }

}

