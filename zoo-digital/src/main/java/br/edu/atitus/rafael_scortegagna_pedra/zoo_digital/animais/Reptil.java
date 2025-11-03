package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;

// O novo grupo da atividade
public abstract class Reptil extends Animal {
    public Reptil(String nome, int idade, String especie) {
        super(nome, idade, especie);
    }
    @Override
    public void comer() {
        System.out.println(getNome() + " (réptil) está comendo.");
    }
}