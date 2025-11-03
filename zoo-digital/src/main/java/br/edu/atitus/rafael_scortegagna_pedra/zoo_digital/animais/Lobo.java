package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;
import br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.comportamentos.*;

public class Lobo extends Mamifero implements Corredor, Predador {
    public Lobo(String nome, int idade) {
        super(nome, idade, "Lobo");
    }
    @Override public void emitirSom() { System.out.println(getNome() + " uiva: Auuuuuuu!"); }
    @Override public void correr() { System.out.println(getNome() + " está correndo pela floresta."); }
    @Override public void cacar() { System.out.println(getNome() + " está caçando em matilha."); }
}