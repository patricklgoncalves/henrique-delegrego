public class Exerc9 {

    public static void main(String[] args) {

        Carro carro = new Carro();

        try {

            System.out.println("Velocidade inicial: "
                    + carro.getVelocidade());

            carro.acelerar(15);

            System.out.println("Velocidade após acelerar: "
                    + carro.getVelocidade());

            carro.reduzir(10);

            System.out.println("Velocidade após reduzir: "
                    + carro.getVelocidade());

            // Teste de valor inválido
            carro.acelerar(25);

        } catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());
        }
    }
}