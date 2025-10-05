public class Frequencia {
    private int presencas;

    public void setPresencas(int presencas) {
        this.presencas = presencas;
    }

    public void calcularPercentual(int totalAulas) {
        double percentual = (presencas / (double) totalAulas) * 100;
        System.out.println("Percentual de presença: " + percentual + "%");
    }
}
