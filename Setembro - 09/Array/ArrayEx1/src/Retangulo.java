public class Retangulo {
    private double altura;
    private double largura;

    // Método construtor
    public Retangulo(double altura, double largura) {
        setAltura(altura);
        setLargura(largura);
    }

    // Getter da altura
    public double getAltura() {
        return altura;
    }

    // Setter da altura
    public void setAltura(double altura) {
        if (altura <= 0) {
            throw new IllegalArgumentException("A altura deve ser maior que zero.");
        }

        this.altura = altura;
    }

    // Getter da largura
    public double getLargura() {
        return largura;
    }

    // Setter da largura
    public void setLargura(double largura) {
        if (largura <= 0) {
            throw new IllegalArgumentException("A largura deve ser maior que zero.");
        }

        this.largura = largura;
    }

    // Método para calcular a área
    public double calcularArea() {
        return altura * largura;
    }

    // Método para calcular o perímetro
    public double calcularPerimetro() {
        return 2 * (altura + largura);
    }

    // Método toString
    @Override
    public String toString() {
        return "Retangulo{" +
                "altura=" + altura +
                ", largura=" + largura +
                ", area=" + calcularArea() +
                ", perimetro=" + calcularPerimetro() +
                '}';
    }
}