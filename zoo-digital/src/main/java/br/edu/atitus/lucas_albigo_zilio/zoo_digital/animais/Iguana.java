package br.edu.atitus.lucas_albigo_zilio.zoo_digital.animais;

import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Corrida;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies.Reptil;

public final class Iguana extends Reptil implements Corrida {

    public Iguana(String nome, int idade) {
        super(nome, idade, true);
    }

    @Override public void comer()     { this.comer("folhas e frutas"); }
    @Override public void emitirSom() { System.out.println(getNome() + " está assobiando suavemente!"); }
    @Override public void correr()    { System.out.println(getNome() + " está correndo em duas patas para escapar!"); }
}
