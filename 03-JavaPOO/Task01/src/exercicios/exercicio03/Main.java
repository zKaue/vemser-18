package exercicios.exercicio03;

public class Main {
    public static void main(String[] args) {

        Guerreiro guerreiro = new Guerreiro("Guerreiro", 100, 5, 15);
        Mago mago = new Mago("Mago", 80, 5, 30);
        Arqueiro arqueiro = new Arqueiro("Arqueiro", 90, 5);

        System.out.println("=== GUERREIRO ===");

        System.out.println("VIDA INICIAL: " + guerreiro.getVida());

        guerreiro.receberDano(40);

        System.out.println("VIDA APÓS RECEBER 40 DE DANO: " + guerreiro.getVida());

        System.out.println("\n=== MAGO ===");

        System.out.println("MANA INICIAL: " + mago.getMana());
        System.out.println("VIDA DO GUERREIRO: " + guerreiro.getVida());

        mago.atacar(guerreiro);

        System.out.println("MANA APÓS ATAQUE: " + mago.getMana());
        System.out.println("VIDA DO GUERREIRO APÓS ATAQUE: " + guerreiro.getVida());

        System.out.println("\n=== ARQUEIRO ===");

        System.out.println("VIDA INICIAL DO MAGO: " + mago.getVida());

        arqueiro.atacar(mago);

        System.out.println("VIDA DO MAGO APÓS ATAQUE: " + mago.getVida());

        System.out.println("\n=== TESTE DE MANA INSUFICIENTE ===");

        mago.atacar(arqueiro);
        mago.atacar(arqueiro);
        mago.atacar(arqueiro);

        System.out.println("MANA RESTANTE: " + mago.getMana());
        System.out.println("VIDA FINAL DO ARQUEIRO: " + arqueiro.getVida());
    }
}