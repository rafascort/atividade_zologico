package br.edu.atitus.rafael_scortegagna_pedra.zoo_digital.animais;

public abstract class Animal {

    private String nome;
    private int idade;
    private String especie;
    private static int contador = 0; // Atributo estático

    public Animal(String nome, int idade, String especie) {
        this.nome = nome;
        this.idade = idade;
        this.especie = especie;
        Animal.contador++;
    }

    public abstract void emitirSom();
    public abstract void comer();

    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public String getEspecie() { return especie; }
    public static int getContador() { return contador; } // Método estático

    @Override
    public String toString() {
        return "Nome: " + nome + ", Idade: " + idade + ", Espécie: " + especie;
    }
}