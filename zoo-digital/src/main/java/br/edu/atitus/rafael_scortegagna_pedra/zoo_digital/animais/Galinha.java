package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;
import br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.comportamentos.*;

public class Galinha extends Ave implements Corredor {
    public Galinha(String nome, int idade) { super(nome, idade, "Galinha"); }
    @Override public void emitirSom() { System.out.println(getNome() + " cacareja: Cocoricó!"); }
    @Override public void correr() { System.out.println(getNome() + " está ciscando e correndo."); }
}