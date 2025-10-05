public class SistemaDeVideo extends EquipamentoEletronico {
    private String marca;
    private String modelo;
    private String tipo;
    private String resolucao;

    public SistemaDeVideo(float tensao, float consumo, String marca, String modelo, String tipo, String resolucao) {
        super(tensao, consumo);
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.resolucao = resolucao;
    }

    @Override
    public String toString() {
        return "Sistema de Vídeo [" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", tipo='" + tipo + '\'' +
                ", resolução='" + resolucao + '\'' +
                ", " + super.toString() +
                "]";
    }
}