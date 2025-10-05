public class Processador {
    private String modelo;
    private String tipo;

    public Processador(String modelo, String tipo) {
        this.modelo = modelo;
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Processador: " + modelo + " (" + tipo + ")";
    }
}

public class HD {
    private String marca;
    private String tipo;
    private float capacidade;

    public HD(String marca, String tipo, float capacidade) {
        this.marca = marca;
        this.tipo = tipo;
        this.capacidade = capacidade;
    }

    @Override
    public String toString() {
        return "HD: " + marca + " (" + tipo + "), " + capacidade + "GB";
    }
}

public class Memoria {
    private String marca;
    private String tipo;
    private float capacidade;

    public Memoria(String marca, String tipo, float capacidade) {
        this.marca = marca;
        this.tipo = tipo;
        this.capacidade = capacidade;
    }

    @Override
    public String toString() {
        return "Memória: " + marca + " (" + tipo + "), " + capacidade + "GB";
    }
}
