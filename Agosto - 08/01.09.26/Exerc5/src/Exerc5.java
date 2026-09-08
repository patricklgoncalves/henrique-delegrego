public class Exerc5 {

    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario();

        funcionario.identificacao = "001";
        funcionario.nome = "João";
        funcionario.sobrenome = "Silva";
        funcionario.salario = 2000;

        System.out.println("Nome: " + funcionario.nomeCompleto());
        System.out.println("Salário anual: " + funcionario.salarioAnual());

        funcionario.aumentarSalario(50);

        System.out.println("Novo salário: " + funcionario.salario);

    }
}


