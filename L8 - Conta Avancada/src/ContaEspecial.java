public class ContaEspecial extends ContaBancaria {
    private int diasSemJuros;
    private double limite;
    protected CartaoDeCredito cartao;

    public ContaEspecial(Banco banco, int agencia, int numeroDaConta, Pessoa correntista,
                         int diasSemJuros, double limite, CartaoDeCredito cartao) {
        super(banco, agencia, numeroDaConta, correntista);
        this.diasSemJuros = diasSemJuros;
        this.limite = limite;
        this.cartao = cartao;
    }

    @Override
    public String toString() {
        return super.toString() + ", ContaEspecial [diasSemJuros=" + diasSemJuros +
                ", limite=" + limite + ", cartao=" + cartao + "]";
    }
}
