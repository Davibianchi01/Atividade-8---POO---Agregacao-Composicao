public class ContaBancaria {
    protected Banco banco;
    private int agencia;
    private int numeroDaConta;
    private double saldo;
    protected Pessoa correntista;

    public ContaBancaria(Banco banco, int agencia, int numeroDaConta, Pessoa correntista) {
        this.banco = banco;
        this.agencia = agencia;
        this.numeroDaConta = numeroDaConta;
        this.correntista = correntista;
        this.saldo = 0.0;
    }

    public boolean deposito(double valor) {
        if (valor > 0) {
            saldo += valor;
            return true;
        }
        return false;
    }

    public boolean saque(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        return "ContaBancaria [Banco=" + banco + ", Agencia=" + agencia + ", Conta=" + numeroDaConta +
                ", Saldo=" + saldo + ", Correntista=" + correntista + "]";
    }
}
