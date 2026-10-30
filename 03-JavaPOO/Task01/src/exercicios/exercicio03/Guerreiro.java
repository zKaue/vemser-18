package exercicios.exercicio03;

public class Guerreiro extends Personagem {

    private int armadura;

    public Guerreiro(String nome, int vida, int nivel, int armadura) {
        super(nome, vida, nivel);
        this.armadura = armadura;
    }

    public int getArmadura() {
        return armadura;
    }

    public void setArmadura(int armadura) {
        this.armadura = armadura;
    }

    @Override
    public void receberDano(int dano) {

        /*

        LOGICA DO GUERREIRO É, A CADA 1 PONTO DE ARMADURA, REDUZ 1 PONTO DE DANO

        */

        dano = Math.max(0, dano - armadura); //IMPEDE DANO NEGATIVO

        super.receberDano(dano);

    }
}
