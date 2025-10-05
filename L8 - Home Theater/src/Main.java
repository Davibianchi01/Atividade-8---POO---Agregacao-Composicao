public static void main(String[] args) {
    SistemaDeSom som = new SistemaDeSom(220, 150, "Sony", "HT-500", 300);
    SistemaDeVideo video = new SistemaDeVideo(220, 120, "LG", "OLED55", "TV", "4K");

    HomeTheater homeTheater = new HomeTheater(som, video);
    System.out.println(homeTheater);
}
}