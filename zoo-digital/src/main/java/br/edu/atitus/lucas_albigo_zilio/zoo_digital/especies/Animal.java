package br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies;

public abstract class Animal {

    private static int contador = 0;

    public static int getContador() { return contador; }

    public final String VERSAO_APP = "2.5";

    private String  nome;
    private String  especie;
    private Integer idade;

    public Animal(String nome, String especie, Integer idade) {
        this.nome    = nome;
        this.especie = especie;
        this.idade   = idade;
        Animal.contador++;
    }

    public String  getNome()            { return nome; }
    public void    setNome(String v)    { this.nome = v; }
    public String  getEspecie()         { return especie; }
    public void    setEspecie(String v) { this.especie = v; }
    public Integer getIdade()           { return idade; }
    public void    setIdade(Integer v)  { this.idade = v; }

    /** Sobrecarga (polimorfismo estático) */
    public void comer() {
        this.comer("alguma coisa");
    }

    /** final: não pode ser sobrescrito por subclasses */
    public final void comer(String alimento) {
        System.out.println(this.getNome() + " está comendo " + alimento + ".");
    }

    @Override
    public String toString() {
        return "Nome: "  + nome
             + " | Tipo: "  + getClass().getSimpleName()
             + " | Grupo: " + especie
             + " | Idade: " + idade + " anos";
    }

    public abstract void emitirSom();
}
