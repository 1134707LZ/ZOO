package br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies;

public abstract class Peixe extends Animal {

    private String tipoAgua; // Doce | Salgada

    public Peixe(String nome, int idade, String tipoAgua) {
        super(nome, "Peixe", idade);
        this.tipoAgua = tipoAgua;
    }

    public String getTipoAgua()            { return tipoAgua; }
    public void   setTipoAgua(String tipo) { this.tipoAgua = tipo; }
}
