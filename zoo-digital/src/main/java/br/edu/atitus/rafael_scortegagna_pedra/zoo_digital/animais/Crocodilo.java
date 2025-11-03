package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;
import br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.comportamentos.*;

public class Crocodilo extends Reptil implements Corredor, Nadador, Predador {
    public Crocodilo(String nome, int idade) { super(nome, idade, "Crocodilo"); }
    @Override public void emitirSom() { System.out.println(getNome() + " faz um rugido baixo."); }
    @Override public void correr() { System.out.println(getNome() + " está galopando!"); }
    @Override public void nadar() { System.out.println(getNome() + " está submerso, só com os olhos de fora."); }
    @Override public void cacar() { System.out.println(getNome() + " está fazendo o 'giro da morte'."); }
}