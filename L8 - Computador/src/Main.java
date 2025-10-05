public class Main {
    public static void main(String[] args) {
        Processador cpu = new Processador("Intel i7", "Desktop");
        HD hd = new HD("Seagate", "SATA", 1000);
        Memoria ram = new Memoria("Corsair", "DDR4", 16);
        PlacaMae placaMae = new PlacaMae("ASUS B450", "ATX", cpu, hd, ram);
        Gabinete gabinete = new Gabinete("CoolerMaster", "Torre", placaMae);
        Teclado teclado = new Teclado("Logitech", "Mecânico");
        Mouse mouse = new Mouse("Razer", "Óptico");
        Monitor monitor = new Monitor("LG", "LED", "1920x1080");

        Computador pc = new Computador("Dell", "Gamer", gabinete, teclado, mouse, monitor);

        System.out.println(pc);
    }
}
