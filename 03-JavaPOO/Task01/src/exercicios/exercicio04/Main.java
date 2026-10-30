package exercicios.exercicio04;

public class Main {
    public static void main(String[] args) {

        ContaCorrente corrente = new ContaCorrente("Kaue", "1001", 5000, 1000);
        ContaPoupanca poupanca = new ContaPoupanca("Matheus", "2002", 1000);

        System.out.println("CONTA CORRENTE:");

        corrente.depositar(200);
        System.out.println("SALDO APÓS DEPÓSITO: R$ " + corrente.getSaldo());

        System.out.println("SAQUE DE R$ 1000: " + corrente.sacar(1000));
        System.out.println("SALDO FINAL: R$ " + corrente.getSaldo());

        System.out.println("\nCONTA POUPANÇA:");

        poupanca.depositar(200);
        System.out.println("SALDO APÓS DEPÓSITO: R$ " + poupanca.getSaldo());

        System.out.println("SAQUE DE R$ 1500: " + poupanca.sacar(1500));

        poupanca.renderRendimento(0.05);
        System.out.println("SALDO APÓS RENDIMENTO: R$ " + poupanca.getSaldo());

    }
}