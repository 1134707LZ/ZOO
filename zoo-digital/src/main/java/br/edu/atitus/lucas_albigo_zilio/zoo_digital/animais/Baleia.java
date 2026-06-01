package br.edu.atitus.lucas_albigo_zilio.zoo_digital.animais;

import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Nado;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies.Mamifero;

public final class Baleia extends Mamifero implements Nado {

    public Baleia(String nome, Integer idade) {
        super(nome, idade, false);
    }

    @Override public void comer()     { this.comer("krill"); }
    @Override public void emitirSom() { System.out.println(getNome() + " está cantando nas profundezas do mar!"); }
    @Override public void nadar()     { System.out.println(getNome() + " está migrando pelos oceanos!"); }
}
