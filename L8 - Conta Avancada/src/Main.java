public class Main {
    public static void main(String[] args) {
        Pessoa cliente = new Pessoa("Lucas Almeida", "Av. Central, 100");
        Banco banco = new Banco(101, "Banco do Sol", 15);

        // Conta Simples
        ContaSimples contaSimples = new ContaSimples(banco, 1, 12345, cliente);
        contaSimples.deposito(1000);
        contaSimples.depositoPoupanca(500);
        contaSimples.saquePoupanca(200);
        System.out.println(contaSimples);

        // Conta Especial
        CartaoDeCredito cartao = new CartaoDeCredito(9999, "Visa", 5000, "Gold");
        ContaEspecial contaEspecial = new ContaEspecial(banco, 2, 54321, cliente, 30, 2000, cartao);
        contaEspecial.deposito(1500);
        contaEspecial.saque(300);
        System.out.println(contaEspecial);
    }
}
