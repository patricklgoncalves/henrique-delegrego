public class Carro {

    private double velocidade;

    // Construtor
    public Carro() {
        this.velocidade = 0;
    }

    // Getter
    public double getVelocidade() {
        return velocidade;
    }

    // Setter
    public void setVelocidade(double velocidade) {
        if (velocidade < 0 ) {
            throw new IllegalArgumentException("Velocidade não pode ser negativa");
        }
        this.velocidade = velocidade;
    }

    // Método acelerar
    public void acelerar(double valor) throws Exception {

        if (valor >= 0 && valor < 20) {
            setVelocidade(getVelocidade() + valor);
        } else {
            throw new Exception("Valor inválido para acelerar. "
                    + "O valor deve ser maior ou igual a 0 e menor que 20.");
        }
    }

    // Método reduzir
    public void reduzir(double valor) throws Exception {

        if (valor >= 0 && valor < 30) {
            setVelocidade(getVelocidade() - valor);
        } else {
            throw new Exception("Valor inválido para reduzir. "
                    + "O valor deve ser maior ou igual a 0 e menor que 30.");
        }
    }
}