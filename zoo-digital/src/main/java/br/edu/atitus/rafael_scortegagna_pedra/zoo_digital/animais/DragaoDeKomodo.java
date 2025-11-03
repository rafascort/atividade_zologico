package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;
import br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.comportamentos.*;

public class DragaoDeKomodo extends Reptil implements Corredor, Predador {
    public DragaoDeKomodo(String nome, int idade) { super(nome, idade, "Dragão de Komodo"); }
    @Override public void emitirSom() { System.out.println(getNome() + " faz um silvo baixo."); }
    @Override public void correr() { System.out.println(getNome() + " está andando pesadamente."); }
    @Override public void cacar() { System.out.println(getNome() + " está mordendo e esperando o veneno agir."); }
}