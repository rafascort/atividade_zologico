package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;
import br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.comportamentos.*;

public class TartarugaMarinha extends Reptil implements Nadador {
    public TartarugaMarinha(String nome, int idade) { super(nome, idade, "Tartaruga Marinha"); }
    @Override public void emitirSom() { System.out.println(getNome() + " (Tartaruga) respira fundo."); }
    @Override public void nadar() { System.out.println(getNome() + " está nadando com suas nadadeiras."); }
}