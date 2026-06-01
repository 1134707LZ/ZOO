package br.edu.atitus.lucas_albigo_zilio.zoo_digital.app;

import br.edu.atitus.lucas_albigo_zilio.zoo_digital.animais.*;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Corrida;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Nado;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.comportamentos.Voo;
import br.edu.atitus.lucas_albigo_zilio.zoo_digital.especies.Animal;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ZooDigitalApp {

    private static final List<Animal> animais = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════╗");
        System.out.println("║    BEM-VINDO AO ZOO DIGITAL  ║");
        System.out.println("╚══════════════════════════════╝");

        int opcao;
        do {
            exibirMenu();
            opcao = lerInt();
            switch (opcao) {
                case 1:  cadastrarAnimal();  break;
                case 2:  listarTodos();      break;
                case 3:  listarCorredores(); break;
                case 4:  listarNadadores();  break;
                case 5:  listarVoadores();   break;
                case 6:  listarPredadores(); break;
                case 7:  exibirTotal();      break;
                case 0:  System.out.println("\nEncerrando o Zoo Digital. Até logo!"); break;
                default: System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    // ── MENU ──────────────────────────────────────────────────────────────────

    private static void exibirMenu() {
        System.out.println("\n══════════ MENU ══════════");
        System.out.println(" 1 - Cadastrar Animal");
        System.out.println(" 2 - Listar Todos os Animais");
        System.out.println(" 3 - Listar Animais Corredores");
        System.out.println(" 4 - Listar Animais Nadadores");
        System.out.println(" 5 - Listar Animais Voadores");
        System.out.println(" 6 - Listar Animais Predadores");
        System.out.println(" 7 - Exibir Total de Animais");
        System.out.println(" 0 - Sair");
        System.out.print("Escolha: ");
    }

    // ── OPÇÃO 1: CADASTRAR ────────────────────────────────────────────────────

    private static void cadastrarAnimal() {
        System.out.println("\n─── MAMÍFEROS ───────────────────────────────────────");
        System.out.println(" 1-Cachorro  2-Gato  3-Golfinho  4-Lobo  5-Baleia");
        System.out.println("─── AVES ────────────────────────────────────────────");
        System.out.println(" 6-Pato  7-Pinguim  8-Aguia  9-Papagaio");
        System.out.println("─── PEIXES ──────────────────────────────────────────");
        System.out.println("10-PeixeMorcego  11-Traira  12-Tubarao  13-Piranha");
        System.out.println("─── REPTEIS ─────────────────────────────────────────");
        System.out.println("14-Jacare  15-Cobra  16-Tartaruga  17-Iguana");
        System.out.print("Tipo de animal: ");
        int tipo = lerInt();

        if (tipo < 1 || tipo > 17) {
            System.out.println("Tipo inválido.");
            return;
        }

        System.out.print("Nome: ");
        // StringUtils.capitalize: uso da dependência Apache Commons Lang
        String nome = StringUtils.capitalize(scanner.nextLine().trim());
        if (StringUtils.isBlank(nome)) {
            System.out.println("Nome não pode ser vazio.");
            return;
        }

        System.out.print("Idade (anos): ");
        int idade = lerInt();

        Animal animal = null;

        // Aves precisam de cor das penas
        if (tipo >= 6 && tipo <= 9) {
            System.out.print("Cor das penas: ");
            String cor = scanner.nextLine().trim();
            switch (tipo) {
                case 6: animal = new Pato(nome, idade, cor);      break;
                case 7: animal = new Pinguim(nome, idade, cor);   break;
                case 8: animal = new Aguia(nome, idade, cor);     break;
                case 9: animal = new Papagaio(nome, idade, cor);  break;
            }
        } else {
            switch (tipo) {
                case 1:  animal = new Cachorro(nome, idade);      break;
                case 2:  animal = new Gato(nome, idade);          break;
                case 3:  animal = new Golfinho(nome, idade);      break;
                case 4:  animal = new Lobo(nome, idade);          break;
                case 5:  animal = new Baleia(nome, idade);        break;
                case 10: animal = new PeixeMorcego(nome, idade);  break;
                case 11: animal = new Traira(nome, idade);        break;
                case 12: animal = new Tubarao(nome, idade);       break;
                case 13: animal = new Piranha(nome, idade);       break;
                case 14: animal = new Jacare(nome, idade);        break;
                case 15: animal = new Cobra(nome, idade);         break;
                case 16: animal = new Tartaruga(nome, idade);     break;
                case 17: animal = new Iguana(nome, idade);        break;
            }
        }

        if (animal != null) {
            animais.add(animal);  // Upcasting implícito (Animal a = new Cachorro(...))
            System.out.println("✔ " + animal.getNome()
                + " [" + animal.getClass().getSimpleName() + "] cadastrado com sucesso!");
        }
    }

    // ── OPÇÃO 2: LISTAR TODOS ────────────────────────────────────────────────

    private static void listarTodos() {
        if (animais.isEmpty()) { System.out.println("\nNenhum animal cadastrado."); return; }
        System.out.println("\n─── TODOS OS ANIMAIS (" + animais.size() + ") ───");
        for (Animal a : animais) {
            System.out.println("\n" + a);       // polimorfismo: toString() correto
            a.comer();                           // polimorfismo: comer() concreto
            a.emitirSom();                       // polimorfismo: emitirSom() concreto
        }
    }

    // ── OPÇÃO 3: CORREDORES ──────────────────────────────────────────────────

    private static void listarCorredores() {
        System.out.println("\n─── ANIMAIS CORREDORES ───");
        boolean encontrou = false;
        for (Animal a : animais) {
            if (a instanceof Corrida) {
                Corrida corredor = (Corrida) a;   // downcasting seguro
                System.out.println(a);
                corredor.correr();
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Nenhum corredor cadastrado.");
    }

    // ── OPÇÃO 4: NADADORES ───────────────────────────────────────────────────

    private static void listarNadadores() {
        System.out.println("\n─── ANIMAIS NADADORES ───");
        boolean encontrou = false;
        for (Animal a : animais) {
            if (a instanceof Nado) {
                Nado nadador = (Nado) a;           // downcasting seguro
                System.out.println(a);
                nadador.nadar();
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Nenhum nadador cadastrado.");
    }

    // ── OPÇÃO 5: VOADORES ────────────────────────────────────────────────────

    private static void listarVoadores() {
        System.out.println("\n─── ANIMAIS VOADORES ───");
        boolean encontrou = false;
        for (Animal a : animais) {
            if (a instanceof Voo) {
                Voo voador = (Voo) a;              // downcasting seguro
                System.out.println(a);
                voador.voar();
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Nenhum voador cadastrado.");
    }

    // ── OPÇÃO 6: PREDADORES ──────────────────────────────────────────────────

    private static void listarPredadores() {
        System.out.println("\n─── ANIMAIS PREDADORES ───");
        boolean encontrou = false;
        for (Animal a : animais) {
            if (a instanceof Predacao) {
                Predacao predador = (Predacao) a;  // downcasting seguro
                System.out.println(a);
                predador.cacar();
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Nenhum predador cadastrado.");
    }

    // ── OPÇÃO 7: TOTAL (static) ──────────────────────────────────────────────

    private static void exibirTotal() {
        // Animal.getContador() acessa atributo estático da classe
        System.out.println("\nTotal de animais cadastrados: " + Animal.getContador());
    }

    // ── UTILITÁRIOS ──────────────────────────────────────────────────────────

    private static int lerInt() {
        while (true) {
            try {
                String linha = scanner.nextLine().trim();
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Digite um número inteiro: ");
            }
        }
    }
}
