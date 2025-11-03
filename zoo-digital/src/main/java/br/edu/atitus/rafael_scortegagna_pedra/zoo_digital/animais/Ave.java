package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;

public abstract class Ave extends Animal {
    public Ave(String nome, int idade, String especie) {
        super(nome, idade, especie);
    }
    @Override
    public void comer() {
        System.out.println(getNome() + " (ave) está comendo sementes.");
    }
}