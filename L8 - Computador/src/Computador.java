public class Computador {
    private String marca;
    private String tipo;
    private Gabinete gabinete;
    private Teclado teclado;
    private Mouse mouse;
    private Monitor monitor;

    public Computador(String marca, String tipo, Gabinete gabinete, Teclado teclado, Mouse mouse, Monitor monitor) {
        this.marca = marca;
        this.tipo = tipo;
        this.gabinete = gabinete;
        this.teclado = teclado;
        this.mouse = mouse;
        this.monitor = monitor;
    }

    @Override
    public String toString() {
        return "Computador: " + marca + " (" + tipo + ")\n" +
                gabinete + "\n" + teclado + "\n" + mouse + "\n" + monitor;
    }
}
