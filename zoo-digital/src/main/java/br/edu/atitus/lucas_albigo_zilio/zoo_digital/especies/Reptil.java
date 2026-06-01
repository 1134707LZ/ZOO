package br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies;

public abstract class Reptil extends Animal {

    private boolean ectotermico;

    public Reptil(String nome, int idade, boolean ectotermico) {
        super(nome, "Réptil", idade);
        this.ectotermico = ectotermico;
    }

    public boolean isEctotermico()            { return ectotermico; }
    public void    setEctotermico(boolean v)  { this.ectotermico = v; }

    public void termorregular() {
        System.out.println(this.getNome() + " está se aquecendo ao sol.");
    }
}
