public class Aeronave {

    private String modelo;
    private int passageiros;
    private double velocidadeMaxima;
    private double capacidadeCombustivel;
    private double queimaCombustivelPorMinuto;

    public Aeronave(String modelo, int passageiros, double velocidadeMaxima, double capacidadeCombustivel, double queimaCombustivelPorMinuto){
        this.modelo = modelo;
        this.passageiros = passageiros;
        this.velocidadeMaxima = velocidadeMaxima;
        this.capacidadeCombustivel = capacidadeCombustivel;
        this.queimaCombustivelPorMinuto = queimaCombustivelPorMinuto;
    }

    public String getModelo(){
        if(modelo==null || modelo.isBlank()){
            System.out.println("Erro, modelo da aeronave inválida.");
        }else {
            this.modelo = modelo;
        }
            return modelo;
        }
    public int getPassageiros() {
        if (passageiros <= 0) {
            System.out.println("Valor invalido.");
        } else {
            passageiros = passageiros;
        }
        return passageiros;
    }
    public double getVelocidadeMaxima() {
        return velocidadeMaxima;
    }
    public double getCapacidadeCombustivel(){
        return capacidadeCombustivel;
    }

    public double getQueimaCombustivelPorMinuto() {
        return queimaCombustivelPorMinuto;
    }
    public double calcularTempoVoo(){
        return capacidadeCombustivel / queimaCombustivelPorMinuto;
    }

    public double calcularDistanciaMaxima(){
        double tempoEmHoras = calcularTempoVoo() / 60;
        return velocidadeMaxima * tempoEmHoras;
    }
}
