package model;

public class Animal {

	private String nome;
	private String especie;
	private String raca;
	private int idade;

	public Animal() {
		this.nome = "";
		this.especie = "";
		this.raca = "";
		this.idade = 0;
	}

	public Animal(String nome, String especie, String raca, int idade) {
		this.nome = nome;
		this.especie = especie;
		this.raca = raca;
		this.idade = idade;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setEspecie(String especie) {
		this.especie = especie;
	}
	
	public String getEspecie() {
		return especie;
	}
	
	public void setRaca(String raca) {
		this.raca = raca;
	}
	
	public String getRaca() {
		return raca;
	}
	
	public void setIdade(int idade) {
		this.idade = idade;
	}
	
	public int getIdade() {
		return idade;
	}

}
