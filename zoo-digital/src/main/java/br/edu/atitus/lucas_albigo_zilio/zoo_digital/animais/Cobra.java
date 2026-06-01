package br.edu.atitus.lucas_albigo_zilio.zoo_digital.animais;

import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Nado;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies.Reptil;

public final class Cobra extends Reptil implements Predacao, Nado {

    public Cobra(String nome, int idade) {
        super(nome, idade, true);
    }

    @Override public void comer()     { this.comer("roedores"); }
    @Override public void emitirSom() { System.out.println(getNome() + " está sibilando!"); }
    @Override public void nadar()     { System.out.println(getNome() + " está ondulando pela água!"); }
    @Override public void cacar()     { System.out.println(getNome() + " está injetando veneno na presa!"); }
}
