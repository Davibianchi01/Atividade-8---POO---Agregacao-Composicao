public class Carro {
    private String fabricante;
    private String modelo;
    private String cor;
    private int ano;
    protected Pessoa dono;
    protected Motor motor;

    public Carro(String fabricante, String modelo, String cor, int ano, Pessoa dono, Motor motor) {
        this.fabricante = fabricante;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
        this.dono = dono;
        this.motor = motor;
    }

    @Override
    public String toString() {
        return "Carro [" +
                "fabricante='" + fabricante + "', " +
                "modelo='" + modelo + "', " +
                "cor='" + cor + "', " +
                "ano=" + ano + ",\n  " +
                "dono=" + dono + ",\n  " +
                "motor=" + motor +
                "]";
    }
}

