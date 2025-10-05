public class EquipamentoEletronico {
    private float tensa;
    private float consumo;

    public EquipamentoEletronico(float tensa, float consumo) {
        this.tensa = tensa;
        this.consumo = consumo;
    }

    @Override
    public String toString() {
        return "Tensão: " + tensa + "V, Consumo: " + consumo + "W";
    }
}
