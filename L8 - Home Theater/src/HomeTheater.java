public class HomeTheater {
    protected SistemaDeSom som;
    protected SistemaDeVideo video;

    public HomeTheater(SistemaDeSom som, SistemaDeVideo video) {
        this.som = som;
        this.video = video;
    }

    @Override
    public String toString() {
        return "Home Theater:\n" +
                som.toString() + "\n" +
                video.toString();
    }
}