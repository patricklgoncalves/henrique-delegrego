import javax.swing.plaf.synth.SynthOptionPaneUI;

public class Exerc7 {
    public static void main(String[] args) {

        Aeronave aeronave1 = new Aeronave("Boeing 737", 180, 850, 26000, 100);
        Aeronave aeronave2 = new Aeronave("Airbus A320", 186, 830, 24000, 90);
        Aeronave aeronave3 = new Aeronave("Embraer E195", 146, 870, 18000, 80);

        Aeronave[] aeronaves = {
                aeronave1,
                aeronave2,
                aeronave3
        };

        Aeronave maiorPassageiros = aeronaves[0];
        Aeronave maiorTempoVoo = aeronaves[0];
        Aeronave maiorDistancia = aeronaves[0];

        for(int i = 1; i< aeronaves.length; i++){
            if (aeronaves[i].getPassageiros() > maiorPassageiros.getPassageiros()){
                maiorPassageiros = aeronaves[i];
            }
            if(aeronaves[i].calcularTempoVoo() > maiorTempoVoo.calcularTempoVoo()){
                maiorTempoVoo = aeronaves[i];
            }
            if(aeronaves[i].calcularDistanciaMaxima() > maiorDistancia.calcularDistanciaMaxima()){
                maiorDistancia = aeronaves[i];
            }
        }
        System.out.println("=====RESULTADOS=====");

        System.out.println("\nA) Aeronave com mais passsageiros:");
        System.out.println("Modelo: " + maiorPassageiros.getModelo());
        System.out.println("Passageiros: " + maiorPassageiros.getPassageiros());
        System.out.println("\nB) Aeronave que fica mais tempo no ar: ");
        System.out.println("Modelo: " + maiorTempoVoo.getModelo());
        System.out.printf("Tempo de voo: %.2f minutos%n", maiorTempoVoo.calcularTempoVoo());
        System.out.println("\nC) Aeronave que voa mais longe:");
        System.out.println("Modelo: " + maiorDistancia.getModelo());
        System.out.printf("Distancia maxima: %.2f km%n", maiorDistancia.calcularDistanciaMaxima());
    }
}
