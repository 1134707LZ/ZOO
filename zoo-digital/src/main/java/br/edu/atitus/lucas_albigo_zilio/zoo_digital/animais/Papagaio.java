package br.edu.atitus.lucas_albigo_zilio.zoo_digital.animais;

import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Voo;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies.Ave;

public final class Papagaio extends Ave implements Voo {

    public Papagaio(String nome, Integer idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    @Override public void comer()     { this.comer("frutas e sementes"); }
    @Override public void emitirSom() { System.out.println(getNome() + " está repetindo tudo que você disse!"); }
    @Override public void voar()      { System.out.println(getNome() + " está voando entre as árvores coloridas!"); }
}
