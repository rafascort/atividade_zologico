package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;
import br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.comportamentos.*;

public class Serpente extends Reptil implements Corredor, Nadador, Predador {
    public Serpente(String nome, int idade) { super(nome, idade, "Serpente"); }
    @Override public void emitirSom() { System.out.println(getNome() + " sibila: Sssssss!"); }
    @Override public void correr() { System.out.println(getNome() + " está rastejando rapidamente."); }
    @Override public void nadar() { System.out.println(getNome() + " está nadando na superfície."); }
    @Override public void cacar() { System.out.println(getNome() + " está dando o bote."); }
}