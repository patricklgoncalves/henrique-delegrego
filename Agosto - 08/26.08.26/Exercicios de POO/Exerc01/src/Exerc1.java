public class Exerc1 {
    public static void main(String[] args) {

        Usuario pessoa1 = new Usuario();
        pessoa1.nome = "Diogo";
        pessoa1.dataNascimento = "02/04/2003";
        pessoa1.sexo = 'M';
        pessoa1.estadoCivil = "Solteiro";

        System.out.println(pessoa1.nome + "\n" + pessoa1.dataNascimento + "\n" + pessoa1.sexo + "\n" + pessoa1.estadoCivil + "\n");

        Usuario pessoa2 = new Usuario();
        pessoa2.nome = "Eduardo";
        pessoa2.dataNascimento = "27/02/2004";
        pessoa2.sexo = 'M';
        pessoa2.estadoCivil = "União Estável";

        System.out.println("\n" + pessoa2.nome + "\n" + pessoa2.dataNascimento + "\n" + pessoa2.sexo + "\n" + pessoa2.estadoCivil);
    }
}
