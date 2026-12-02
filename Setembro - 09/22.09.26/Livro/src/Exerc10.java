public class Exerc10 {

    public static void main(String[] args) {

        Livro livro = new Livro("Dom Casmurro");

        System.out.println(livro);

        try {

            // Primeiro empréstimo
            livro.emprestar();

            System.out.println(livro);

            // Tentativa de emprestar novamente
            livro.emprestar();

        } catch (IllegalArgumentException e) {

            System.out.println("Erro de argumento: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());

        } finally {

            System.out.println("Operação de empréstimo finalizada.");
        }

        System.out.println();

        try {

            // Devolução
            livro.devolver();

            System.out.println(livro);

            // Tentativa de devolver novamente
            livro.devolver();

        } catch (IllegalArgumentException e) {

            System.out.println("Erro de argumento: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());

        } finally {

            System.out.println("Operação de devolução finalizada.");
        }
    }
}