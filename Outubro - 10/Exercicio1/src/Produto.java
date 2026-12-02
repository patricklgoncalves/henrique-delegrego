public class Produto {
    private String marca;
    private String modelo;
    private double preco;
    private int quantidadeEstoque;

    public Produto(String marca, String modelo, double preco, int quantidadeEstoque) {
        setMarca(marca); setModelo(modelo); setPreco(preco); setQuantidadeEstoque(quantidadeEstoque);
    }
    public String getMarca() { return marca; }
    public void setMarca(String v) { if (v == null || v.isBlank()) throw new IllegalArgumentException("Marca obrigatória."); marca = v; }
    public String getModelo() { return modelo; }
    public void setModelo(String v) { if (v == null || v.isBlank()) throw new IllegalArgumentException("Modelo obrigatório."); modelo = v; }
    public double getPreco() { return preco; }
    public void setPreco(double v) { if (v < 0) throw new IllegalArgumentException("Preço inválido."); preco = v; }
    public int getQuantidadeEstoque() { return quantidadeEstoque; }
    public void setQuantidadeEstoque(int v) { if (v < 0) throw new IllegalArgumentException("Estoque inválido."); quantidadeEstoque = v; }

    public void adicionarEstoque(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade a adicionar deve ser positiva.");
        quantidadeEstoque += quantidade;
    }
    public void vender(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade de venda deve ser positiva.");
        if (quantidade > quantidadeEstoque) throw new IllegalArgumentException("Estoque insuficiente.");
        quantidadeEstoque -= quantidade;
    }
    @Override public String toString() {
        return "Produto [marca=" + marca + ", modelo=" + modelo + ", preço=" + preco
                + ", estoque=" + quantidadeEstoque + "]";
    }
}
