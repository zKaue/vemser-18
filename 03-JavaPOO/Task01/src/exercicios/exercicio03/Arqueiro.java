package exercicios.exercicio03;

public class Arqueiro extends Personagem {

    public Arqueiro(String nome, int vida, int nivel) {
        super(nome, vida, nivel);
    }

    @Override
    public void atacar(Personagem alvo) {

        /*

        LOGICA SIMPLES DE CRITICO, 20% DE CHANCE DE ATACAR COM DANO DUPLICADO

         */

        int dano = getNivel() * 2;

        if(Math.random() <= 0.20){
            dano *= 2;
        }

        alvo.receberDano(dano);
    }
}
