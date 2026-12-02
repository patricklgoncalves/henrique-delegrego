public class Conta {
    private String nomeTitular;
    private double saldo;
    private static final double TAXA_MENSAL = 0.01;

    public Conta(String nomeTitular, double saldoInicial) {
        setNomeTitular(nomeTitular);
        if (saldoInicial < 0) throw new IllegalArgumentException("Saldo inicial não pode ser negativo.");
        this.saldo = saldoInicial;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String v) {
        if (v == null || v.isBlank()) throw new IllegalArgumentException("Titular obrigatório.");
        nomeTitular = v;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double v) {
        if (v < 0) throw new IllegalArgumentException("Saldo não pode ser negativo.");
        saldo = v;
    }

    public void sacar(double valor) {
        if (valor <= 0) throw new IllegalArgumentException("O saque deve ser maior que zero.");
        if (valor > saldo) throw new IllegalStateException("Saldo insuficiente para o saque.");
        saldo -= valor;
    }

    public void depositar(double valor) {
        if (valor <= 0) throw new IllegalArgumentException("O depósito deve ser maior que zero.");
        saldo += valor;
    }

    public void transferir(Conta destino, double valor) {
        if (destino == null) throw new IllegalArgumentException("Conta de destino inválida.");
        if (destino == this) throw new IllegalArgumentException("Não é possível transferir para a mesma conta.");
        if (valor <= 0) throw new IllegalArgumentException("A transferência deve ser maior que zero.");
        if (valor > saldo) throw new IllegalStateException("Saldo insuficiente para a transferência.");
        this.saldo -= valor;
        destino.saldo += valor;
    }

    public double simularInvestimento(double valor, int meses) {
        if (valor <= 0 || meses < 0)
            throw new IllegalArgumentException("Valor deve ser positivo e meses não negativos.");
        return valor * Math.pow(1 + TAXA_MENSAL, meses);
    }

    @Override
    public String toString() {
        return "Conta [titular=" + nomeTitular + ", saldo=R$ " + String.format("%.2f", saldo) + "]";
    }
}
