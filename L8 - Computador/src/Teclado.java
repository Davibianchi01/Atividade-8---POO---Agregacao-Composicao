public class Teclado {
    private String marca;
    private String tipo;

    public Teclado(String marca, String tipo) {
        this.marca = marca;
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Teclado: " + marca + " (" + tipo + ")";
    }
}

public class Mouse {
    private String marca;
    private String tipo;

    public Mouse(String marca, String tipo) {
        this.marca = marca;
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Mouse: " + marca + " (" + tipo + ")";
    }
}

public class Monitor {
    private String marca;
    private String tipo;
    private String resolucao;

    public Monitor(String marca, String tipo, String resolucao) {
        this.marca = marca;
        this.tipo = tipo;
        this.resolucao = resolucao;
    }

    @Override
    public String toString() {
        return "Monitor: " + marca + " (" + tipo + "), Resolução: " + resolucao;
    }
}
