public class Endereco {
    private String uf, cidade, cep, logradouro;
    private int numero;

    public Endereco(String uf, String cidade, String cep, String logradouro, int numero) {
        setUf(uf);
        setCidade(cidade);
        setCep(cep);
        setLogradouro(logradouro);
        setNumero(numero);
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String v) {
        if (v == null || v.isBlank()) throw new IllegalArgumentException("UF obrigatória.");
        uf = v;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String v) {
        if (v == null || v.isBlank()) throw new IllegalArgumentException("Cidade obrigatória.");
        cidade = v;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String v) {
        if (v == null || v.isBlank()) throw new IllegalArgumentException("CEP obrigatório.");
        cep = v;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String v) {
        if (v == null || v.isBlank()) throw new IllegalArgumentException("Logradouro obrigatório.");
        logradouro = v;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int v) {
        if (v < 0) throw new IllegalArgumentException("Número inválido.");
        numero = v;
    }

    @Override
    public String toString() {
        return logradouro + ", " + numero + " - " + cidade + "/" + uf + ", CEP " + cep;
    }
}
