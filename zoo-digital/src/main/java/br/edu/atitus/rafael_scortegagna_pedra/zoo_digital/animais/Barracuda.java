package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;
import br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.comportamentos.*;

public class Barracuda extends Peixe implements Nadador, Predador {
    public Barracuda(String nome, int idade) { super(nome, idade, "Barracuda"); }
    @Override public void emitirSom() { System.out.println(getNome() + " (Barracuda) não emite som."); }
    @Override public void nadar() { System.out.println(getNome() + " está patrulhando o recife."); }
    @Override public void cacar() { System.out.println(getNome() + " está dando um bote veloz."); }
}