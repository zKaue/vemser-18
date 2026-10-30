package exercicios.exercicio04;

public class ContaPoupanca extends ContaBancaria {

    public ContaPoupanca(String titular, String numeroConta, double saldo) {
        super(titular, numeroConta, saldo);
    }

    public void renderRendimento(double taxa) {

        double rendimento = getSaldo() * taxa;
        depositar(rendimento);

    }

    @Override
    public boolean sacar(double valor) {

        if(valor > 0 && valor <= getSaldo()) {
            return super.sacar(valor); //CHAMA O METODO DA CLASSE MÃE
        }
        return false;
    }

}
