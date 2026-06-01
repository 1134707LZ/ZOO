package br.edu.atitus.lucas_albigo_zilio.zoo_digital.animais;

import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Voo;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies.Ave;

public final class Aguia extends Ave implements Voo, Predacao {

    public Aguia(String nome, Integer idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    @Override public void comer()     { this.comer("pequenos mamíferos"); }
    @Override public void emitirSom() { System.out.println(getNome() + " soltando seu grito imponente!"); }
    @Override public void voar()      { System.out.println(getNome() + " está sobrevoando as montanhas!"); }
    @Override public void cacar()     { System.out.println(getNome() + " está mergulhando em alta velocidade sobre a presa!"); }
}
