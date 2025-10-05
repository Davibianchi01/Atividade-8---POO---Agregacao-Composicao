public static void Main(String[] args) {
    Pessoa pessoa = new Pessoa("Ana Souza", "Rua das Flores, 123");
    Motor motor = new Motor("Honda", 130.5f, 4, "Gasolina");
    Carro carro = new Carro("Honda", "Civic", "Prata", 2022, pessoa, motor);

    System.out.println(carro);
}
