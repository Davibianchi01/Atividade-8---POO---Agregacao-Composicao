public class CartaoDeCredito {
    private int numero;
    private String operador;
    private double limite;
    private String tipoDeCartao;

    public CartaoDeCredito(int numero, String operador, double limite, String tipoDeCartao) {
        this.numero = numero;
        this.operador = operador;
        this.limite = limite;
        this.tipoDeCartao = tipoDeCartao;
    }

    @Override
    public String toString() {
        return "CartaoDeCredito [numero=" + numero + ", operador='" + operador +
                "', limite=" + limite + ", tipo='" + tipoDeCartao + "']";
    }
}
