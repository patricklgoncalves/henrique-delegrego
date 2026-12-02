import java.util.ArrayList;

public class ListaRetangulos {
    private ArrayList<Retangulo> retangulos;

    // Método construtor
    public ListaRetangulos() {
        retangulos = new ArrayList<>();
    }

    // Getter
    public ArrayList<Retangulo> getRetangulos() {
        return retangulos;
    }

    // Setter
    public void setRetangulos(ArrayList<Retangulo> retangulos) {
        if (retangulos == null) {
            throw new IllegalArgumentException("A lista não pode ser nula.");
        }

        this.retangulos = retangulos;
    }

    // Adicionar um retângulo na lista
    public void adicionarRetangulo(Retangulo retangulo) {
        if (retangulo == null) {
            throw new IllegalArgumentException("O retângulo não pode ser nulo.");
        }

        retangulos.add(retangulo);
    }

    // Retorna o retângulo com a maior área
    public Retangulo obterMaiorArea() {
        if (retangulos.isEmpty()) {
            throw new IllegalStateException("A lista de retângulos está vazia.");
        }

        Retangulo maior = retangulos.get(0);

        for (Retangulo retangulo : retangulos) {
            if (retangulo.calcularArea() > maior.calcularArea()) {
                maior = retangulo;
            }
        }

        return maior;
    }

    // Retorna o retângulo com o maior perímetro
    public Retangulo obterMaiorPerimetro() {
        if (retangulos.isEmpty()) {
            throw new IllegalStateException("A lista de retângulos está vazia.");
        }

        Retangulo maior = retangulos.get(0);

        for (Retangulo retangulo : retangulos) {
            if (retangulo.calcularPerimetro() > maior.calcularPerimetro()) {
                maior = retangulo;
            }
        }

        return maior;
    }

    // Método toString
    @Override
    public String toString() {
        return "ListaRetangulos{" +
                "retangulos=" + retangulos +
                '}';
    }
}
