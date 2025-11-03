package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;
import br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.comportamentos.*;

public class Coruja extends Ave implements Voador, Predador {
    public Coruja(String nome, int idade) { super(nome, idade, "Coruja"); }
    @Override public void emitirSom() { System.out.println(getNome() + " pia: Huu huu!"); }
    @Override public void voar() { System.out.println(getNome() + " está voando silenciosamente."); }
    @Override public void cacar() { System.out.println(getNome() + " está caçando um roedor."); }
}