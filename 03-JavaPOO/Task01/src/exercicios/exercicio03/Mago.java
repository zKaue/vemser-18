package exercicios.exercicio03;

public class Mago extends Personagem {

    private int mana;

    public Mago(String nome, int vida, int nivel, int mana) {
        super(nome, vida, nivel);
        this.mana = mana;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    @Override
    public void atacar(Personagem alvo) {

        /*

        CADA ATAQUE DO MAGO CONSUME 10 MANA

         */

        if(getMana() < 10){
            return;
        }

        setMana(getMana() - 10);
        super.atacar(alvo);

    }
}
