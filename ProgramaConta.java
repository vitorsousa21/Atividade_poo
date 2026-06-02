public class ProgramaConta {
    public static void main(String[] args) {

        // Conta
        Conta conta1 = new Conta();

        conta1.setTitular("Carlos Vitor");
        conta1.setNumero(1);
        conta1.setSaldo(50);

        System.out.println("Titular: " + conta1.getTitular());
        System.out.println("Número da conta: " + conta1.getNumero());
        System.out.println("Saldo: " + conta1.getSaldo());

        conta1.sacar(25);
        conta1.depositar(230);

        // Diretor
        Diretor diretor = new Diretor();
        diretor.setSenha(12345678);

        System.out.println("\nAutenticação Diretor:");
        System.out.println(diretor.autenticar(12345678));

        // Gerente
        Gerente gerente = new Gerente();
        gerente.setSenha(123456);

        System.out.println("\nAutenticação Gerente:");
        System.out.println(gerente.autenticar(12345));

        // Cliente
        Cliente cliente = new Cliente();
        cliente.setSenha(1234);

        System.out.println("\nAutenticação Cliente:");
        System.out.println(cliente.autenticar(1234));
    }
}