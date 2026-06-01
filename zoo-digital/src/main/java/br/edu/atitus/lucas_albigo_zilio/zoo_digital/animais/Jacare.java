package br.edu.atitus.lucas_albigo_zilio.zoo_digital.animais;

import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Corrida;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Nado;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies.Reptil;

public final class Jacare extends Reptil implements Nado, Corrida, Predacao {

    public Jacare(String nome, int idade) {
        super(nome, idade, true);
    }

    @Override public void comer()     { this.comer("peixes e mamíferos"); }
    @Override public void emitirSom() { System.out.println(getNome() + " está rosnando!"); }
    @Override public void nadar()     { System.out.println(getNome() + " está deslizando pelo rio silenciosamente!"); }
    @Override public void correr()    { System.out.println(getNome() + " está correndo em curta distância surpreendentemente rápido!"); }
    @Override public void cacar()     { System.out.println(getNome() + " está imóvel esperando a presa se aproximar!"); }
}
