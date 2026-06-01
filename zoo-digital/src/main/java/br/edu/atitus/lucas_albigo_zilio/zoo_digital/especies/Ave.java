package br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies;

public abstract class Ave extends Animal {

    private String corPenas;

    public Ave(String nome, Integer idade, String corPenas) {
        super(nome, "Ave", idade);
        this.corPenas = corPenas;
    }

    public String getCorPenas()           { return corPenas; }
    public void   setCorPenas(String cor) { this.corPenas = cor; }
}
