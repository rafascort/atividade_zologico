package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.app;

// Importa todas as classes de animais (incluindo as novas)
import br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais.*; 
// Importa todas as interfaces de comportamento
import br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.comportamentos.*; 

// Importa a dependência do Maven (do pom.xml)
import org.apache.commons.lang3.StringUtils; 

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class ZooDigitalApp {

    private List<Animal> animais = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Verifica se a dependência foi carregada
        if (StringUtils.isBlank("Teste")) {
             // StringUtils só funciona se o pom.xml estiver correto
        }
        
        ZooDigitalApp app = new ZooDigitalApp();
        app.run();
    }

    /**
     * Loop principal da aplicação CLI
     */
    public void run() {
        boolean running = true;
        System.out.println("Bem-vindo ao Zoo Digital (Maven Edition)!");
        System.out.println("Desenvolvido por: rafael_scortegagna_pedra, RA: 1136090");

        while (running) {
            exibirMenu();
            try {
                int opcao = scanner.nextInt();
                scanner.nextLine(); // Consumir nova linha

                switch (opcao) {
                    case 1:
                        cadastrarAnimal();
                        break;
                    case 2:
                        listarTodosAnimais();
                        break;
                    case 3:
                        listarAnimaisCorredores();
                        break;
                    case 4:
                        listarAnimaisNadadores();
                        break;
                    case 5:
                        listarAnimaisVoadores();
                        break;
                    case 6:
                        listarAnimaisPredadores();
                        break;
                    case 7:
                        exibirTotalDeAnimais();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Obrigado por visitar o Zoo Digital. Até logo!");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida. Por favor, digite um número.");
                scanner.nextLine(); // Limpar buffer do scanner
            }
            pressioneEnterParaContinuar();
        }
        scanner.close();
    }

    private void exibirMenu() {
        System.out.println("\n--- Menu Principal ---");
        System.out.println("1. Cadastrar Animal");
        System.out.println("2. Listar Todos Animais (Polimorfismo)");
        System.out.println("3. Listar Animais Corredores (Casting)");
        System.out.println("4. Listar Animais Nadadores (Casting)");
        System.out.println("5. Listar Animais Voadores (Casting)");
        System.out.println("6. Listar Animais Predadores (Casting)");
        System.out.println("7. Exibir Total de Animais (Static)");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    /**
     * 1. Cadastrar Animal (Upcasting)
     */
    private void cadastrarAnimal() {
        System.out.println("\n--- Cadastro de Animal ---");
        System.out.println("Escolha o GRUPO:");
        System.out.println("1. Mamífero");
        System.out.println("2. Ave");
        System.out.println("3. Peixe");
        System.out.println("4. Réptil");
        System.out.print("Grupo: ");

        int grupo = scanner.nextInt();
        scanner.nextLine();

        Animal novoAnimal = null;
        String nome = "";
        int idade = 0;

        // Validação de Nome com Apache Commons Lang
        while (StringUtils.isBlank(nome)) {
            System.out.print("Digite o nome: ");
            nome = scanner.nextLine();
            if (StringUtils.isBlank(nome)) {
                System.out.println("Nome não pode ser vazio.");
            }
        }

        System.out.print("Digite a idade: ");
        idade = scanner.nextInt();
        scanner.nextLine();

        try {
            switch (grupo) {
                case 1: novoAnimal = cadastrarMamifero(nome, idade); break;
                case 2: novoAnimal = cadastrarAve(nome, idade); break;
                case 3: novoAnimal = cadastrarPeixe(nome, idade); break;
                case 4: novoAnimal = cadastrarReptil(nome, idade); break;
                default: System.out.println("Grupo inválido.");
            }

            if (novoAnimal != null) {
                animais.add(novoAnimal); // Upcasting
                System.out.println(novoAnimal.getEspecie() + " (" + novoAnimal.getNome() + ") cadastrado!");
            }
        } catch (Exception e) {
            System.out.println("Erro no cadastro: " + e.getMessage());
        }
    }

    // Métodos auxiliares para cadastro (ATUALIZADOS COM NOVOS ANIMAIS)
    private Mamifero cadastrarMamifero(String nome, int idade) {
        System.out.println("Tipos de Mamífero: 1. Lobo, 2. Baleia");
        System.out.print("Tipo: ");
        int tipo = scanner.nextInt(); scanner.nextLine();
        switch (tipo) {
            case 1: return new Lobo(nome, idade);
            case 2: return new Baleia(nome, idade);
            default: System.out.println("Tipo inválido."); return null;
        }
    }

    private Ave cadastrarAve(String nome, int idade) {
        System.out.println("Tipos de Ave: 1. Coruja, 2. Galinha");
        System.out.print("Tipo: ");
        int tipo = scanner.nextInt(); scanner.nextLine();
        switch (tipo) {
            case 1: return new Coruja(nome, idade);
            case 2: return new Galinha(nome, idade);
            default: System.out.println("Tipo inválido."); return null;
        }
    }

    private Peixe cadastrarPeixe(String nome, int idade) {
        System.out.println("Tipos de Peixe: 1. Peixe-Palhaço, 2. Barracuda");
        System.out.print("Tipo: ");
        int tipo = scanner.nextInt(); scanner.nextLine();
        switch (tipo) {
            case 1: return new PeixePalhaco(nome, idade);
            case 2: return new Barracuda(nome, idade);
            default: System.out.println("Tipo inválido."); return null;
        }
    }
    
    private Reptil cadastrarReptil(String nome, int idade) {
        System.out.println("Tipos de Réptil: 1. Crocodilo, 2. Serpente, 3. Tartaruga Marinha, 4. Dragão de Komodo");
        System.out.print("Tipo: ");
        int tipo = scanner.nextInt(); scanner.nextLine();
        switch (tipo) {
            case 1: return new Crocodilo(nome, idade);
            case 2: return new Serpente(nome, idade);
            case 3: return new TartarugaMarinha(nome, idade);
            case 4: return new DragaoDeKomodo(nome, idade);
            default: System.out.println("Tipo inválido."); return null;
        }
    }

    /**
     * 2. Listar Todos Animais (Polimorfismo)
     */
    private void listarTodosAnimais() {
        System.out.println("\n--- Lista de Todos os Animais ---");
        if (animais.isEmpty()) {
            System.out.println("O zoológico está vazio.");
            return;
        }
        for (Animal animal : animais) {
            System.out.println("-------------------------");
            System.out.println(animal.toString()); 
            animal.emitirSom(); // Polimorfismo
            animal.comer();     // Polimorfismo
        }
    }

    /**
     * 3. Listar Animais Corredores (instanceof e Downcasting)
     */
    private void listarAnimaisCorredores() {
        System.out.println("\n--- Lista de Animais Corredores ---");
        int count = 0;
        for (Animal animal : animais) {
            if (animal instanceof Corredor) { // instanceof
                System.out.println("-------------------------");
                System.out.println(animal.toString());
                Corredor corredor = (Corredor) animal; // Downcasting
                corredor.correr();
                count++;
            }
        }
        if (count == 0) { System.out.println("Nenhum animal corredor encontrado."); }
    }

    /**
     * 4. Listar Animais Nadadores (instanceof e Downcasting)
     */
    private void listarAnimaisNadadores() {
        System.out.println("\n--- Lista de Animais Nadadores ---");
        int count = 0;
        for (Animal animal : animais) {
            if (animal instanceof Nadador) {
                System.out.println("-------------------------");
                System.out.println(animal.toString());
                Nadador nadador = (Nadador) animal;
                nadador.nadar();
                count++;
            }
        }
        if (count == 0) { System.out.println("Nenhum animal nadador encontrado."); }
    }

    /**
     * 5. Listar Animais Voadores (instanceof e Downcasting)
     */
    private void listarAnimaisVoadores() {
        System.out.println("\n--- Lista de Animais Voadores ---");
        int count = 0;
        for (Animal animal : animais) {
            if (animal instanceof Voador) {
                System.out.println("-------------------------");
                System.out.println(animal.toString());
                Voador voador = (Voador) animal;
                voador.voar();
                count++;
            }
        }
        if (count == 0) { System.out.println("Nenhum animal voador encontrado."); }
    }

    /**
     * 6. Listar Animais Predadores (instanceof e Downcasting)
     */
    private void listarAnimaisPredadores() {
        System.out.println("\n--- Lista de Animais Predadores ---");
        int count = 0;
        for (Animal animal : animais) {
            if (animal instanceof Predador) {
                System.out.println("-------------------------");
                System.out.println(animal.toString());
                Predador predador = (Predador) animal;
                predador.cacar();
                count++;
            }
        }
        if (count == 0) { System.out.println("Nenhum animal predador encontrado."); }
    }

    /**
     * 7. Exibir Total de Animais (Atributo e Método static)
     */
    private void exibirTotalDeAnimais() {
        System.out.println("\n--- Total de Animais no Zoo ---");
        int total = Animal.getContador(); // Acesso ao método estático
        System.out.println("O zoológico abriga atualmente " + total + " animais.");
    }
    
    private void pressioneEnterParaContinuar() {
        System.out.println("\n(Pressione ENTER para voltar ao menu)");
        scanner.nextLine();
    }
}