public class PlacaMae {
    private String modelo;
    private String tipo;
    private Processador processador;
    private HD hd;
    private Memoria memoria;

    public PlacaMae(String modelo, String tipo, Processador processador, HD hd, Memoria memoria) {
        this.modelo = modelo;
        this.tipo = tipo;
        this.processador = processador;
        this.hd = hd;
        this.memoria = memoria;
    }

    @Override
    public String toString() {
        return "Placa-mãe: " + modelo + " (" + tipo + ")\n" +
                processador + "\n" + hd + "\n" + memoria;
    }
}

public class Gabinete {
    private String modelo;
    private String tipo;
    private PlacaMae placaMae;

    public Gabinete(String modelo, String tipo, PlacaMae placaMae) {
        this.modelo = modelo;
        this.tipo = tipo;
        this.placaMae = placaMae;
    }

    @Override
    public String toString() {
        return "Gabinete: " + modelo + " (" + tipo + ")\n" + placaMae;
    }
}
