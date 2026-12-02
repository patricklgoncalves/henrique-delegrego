//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        try {
            Retangulo r1 = new Retangulo(5, 10);
            Retangulo r2 = new Retangulo(8, 4);
            Retangulo r3 = new Retangulo(3, 15);

            ListaRetangulos lista = new ListaRetangulos();

            lista.adicionarRetangulo(r1);
            lista.adicionarRetangulo(r2);
            lista.adicionarRetangulo(r3);

            System.out.println("Retângulos cadastrados:");
            System.out.println(lista);

            System.out.println("\nRetângulo com maior área:");
            System.out.println(lista.obterMaiorArea());

            System.out.println("\nRetângulo com maior perímetro:");
            System.out.println(lista.obterMaiorPerimetro());

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}