import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class MateriaisConstrucao {
    private final List<Produto> produtos = new ArrayList<>();
    public void adicionarProduto(Produto p) {
        if (p == null) throw new IllegalArgumentException("Produto não pode ser nulo.");
        produtos.add(p);
    }
    public Optional<Produto> obterProdutoMaisCaroDaMarca(String marca) {
        return produtos.stream().filter(p -> p.getMarca().equalsIgnoreCase(marca))
                .max(Comparator.comparingDouble(Produto::getPreco));
    }
    public List<Produto> buscarPorMarcaEIntervalo(String marca, double minimo, double maximo) {
        if (minimo < 0 || maximo < minimo) throw new IllegalArgumentException("Intervalo de preço inválido.");
        List<Produto> resultado = new ArrayList<>();
        for (Produto p : produtos) {
            if (p.getMarca().equalsIgnoreCase(marca) && p.getPreco() >= minimo && p.getPreco() <= maximo)
                resultado.add(p);
        }
        return resultado;
    }
}
