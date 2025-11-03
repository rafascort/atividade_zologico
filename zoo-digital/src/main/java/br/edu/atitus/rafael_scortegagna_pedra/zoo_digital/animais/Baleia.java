package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;
import br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.comportamentos.*;

public class Baleia extends Mamifero implements Nadador, Predador {
    public Baleia(String nome, int idade) { super(nome, idade, "Baleia"); }
    @Override public void emitirSom() { System.out.println(getNome() + " canta: *som profundo de baleia*"); }
    @Override public void nadar() { System.out.println(getNome() + " está nadando no oceano."); }
    @Override public void cacar() { System.out.println(getNome() + " está filtrando krill."); }
}