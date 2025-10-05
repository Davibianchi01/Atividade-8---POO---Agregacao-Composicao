public class Motor {
    private String marca;
    private float potencia;
    private int cilindros;
    private String combustivel;

    public Motor(String marca, float potencia, int cilindros, String combustivel) {
        this.marca = marca;
        this.potencia = potencia;
        this.cilindros = cilindros;
        this.combustivel = combustivel;
    }

    @Override
    public String toString() {
        return "Motor [marca='" + marca + "', potencia=" + potencia + "cv, cilindros=" + cilindros + ", combustivel='" + combustivel + "']";
    }
}
