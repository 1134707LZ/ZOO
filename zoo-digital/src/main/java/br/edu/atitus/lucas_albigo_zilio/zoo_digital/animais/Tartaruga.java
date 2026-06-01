package br.edu.atitus.lucas_albigo_zilio.zoo_digital.animais;

import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Nado;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies.Reptil;

public final class Tartaruga extends Reptil implements Nado {

    public Tartaruga(String nome, int idade) {
        super(nome, idade, true);
    }

    @Override public void comer()     { this.comer("algas e medusas"); }
    @Override public void emitirSom() { System.out.println(getNome() + " emitindo sons suaves!"); }
    @Override public void nadar()     { System.out.println(getNome() + " está nadando lentamente com suas nadadeiras!"); }
}
