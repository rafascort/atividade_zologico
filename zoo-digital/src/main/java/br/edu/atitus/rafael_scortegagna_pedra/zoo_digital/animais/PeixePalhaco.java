package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;
import br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.comportamentos.*;

public class PeixePalhaco extends Peixe implements Nadador {
    public PeixePalhaco(String nome, int idade) { super(nome, idade, "Peixe-Palhaço"); }
    @Override public void emitirSom() { System.out.println(getNome() + " faz: *sons de estalo*"); }
    @Override public void nadar() { System.out.println(getNome() + " está nadando na anêmona."); }
}