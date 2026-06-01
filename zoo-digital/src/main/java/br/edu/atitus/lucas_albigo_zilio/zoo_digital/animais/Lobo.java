package br.edu.atitus.lucas_albigo_zilio.zoo_digital.animais;

import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Corrida;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies.Mamifero;

public final class Lobo extends Mamifero implements Corrida, Predacao {

    public Lobo(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override public void comer()     { this.comer("presas"); }
    @Override public void emitirSom() { System.out.println(getNome() + " está uivando para a lua!"); }
    @Override public void correr()    { System.out.println(getNome() + " está correndo velozmente pela floresta!"); }
    @Override public void cacar()     { System.out.println(getNome() + " está caçando em matilha!"); }
}
