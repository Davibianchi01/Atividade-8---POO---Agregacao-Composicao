public class SistemaDeSom extends EquipamentoEletronico {
    private String marca;
    private String modelo;
    private float potencia;

    public SistemaDeSom(float tensao, float consumo, String marca, String modelo, float potencia) {
        super(tensao, consumo);
        this.marca = marca;
        this.modelo = modelo;
        this.potencia = potencia;
    }

    @Override
    public String toString() {
        return "Sistema de Som [" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", potencia=" + potencia + "W, " +
                super.toString() +
                "]";
    }
}