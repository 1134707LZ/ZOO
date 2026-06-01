package br.edu.atitus.lucas_albigo_zilio.zoo_digital.animais;

import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Nado;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies.Peixe;

public final class Tubarao extends Peixe implements Nado, Predacao {

    public Tubarao(String nome, int idade) {
        super(nome, idade, "Salgada");
    }

    @Override public void comer()     { this.comer("peixes e mamíferos marinhos"); }
    @Override public void emitirSom() { System.out.println(getNome() + " está cortando a água em silêncio!"); }
    @Override public void nadar()     { System.out.println(getNome() + " está nadando em alta velocidade!"); }
    @Override public void cacar()     { System.out.println(getNome() + " está rastreando a presa com seu olfato apurado!"); }
}
