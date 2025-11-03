package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;

public abstract class Peixe extends Animal {
    public Peixe(String nome, int idade, String especie) {
        super(nome, idade, especie);
    }
    @Override
    public void comer() {
        System.out.println(getNome() + " (peixe) está comendo ração.");
    }
}