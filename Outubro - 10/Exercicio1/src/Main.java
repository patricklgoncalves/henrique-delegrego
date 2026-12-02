public class Main {
    public static void main(String[] args) {
        MateriaisConstrucao loja = new MateriaisConstrucao();
        try {
            loja.adicionarProduto(new Produto("Tigre", "Tubo PVC", 35.90, 20));
            loja.adicionarProduto(new Produto("Tigre", "Conexão", 8.50, 50));
            System.out.println(loja.obterProdutoMaisCaroDaMarca("Tigre").orElse(null));
            System.out.println(loja.buscarPorMarcaEIntervalo("Tigre", 5, 20));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
