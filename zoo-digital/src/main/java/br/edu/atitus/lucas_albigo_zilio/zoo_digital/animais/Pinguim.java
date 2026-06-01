package br.edu.atitus.lucas_albigo_zilio.zoo_digital.animais;

import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Corrida;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Nado;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies.Ave;

public class Pinguim extends Ave implements Nado, Corrida, Predacao {

    public Pinguim(String nome, int idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    @Override public void comer()     { this.comer("peixes"); }
    @Override public void emitirSom() { System.out.println(getNome() + " está grasnando!"); }
    @Override public void nadar()     { System.out.println(getNome() + " está nadando atrás de peixes!"); }
    @Override public void correr()    { System.out.println(getNome() + " está caminhando bamboleando!"); }
    @Override public void cacar()     { System.out.println(getNome() + " está caçando krill no gelo."); }
}
