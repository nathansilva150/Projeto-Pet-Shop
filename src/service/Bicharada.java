package service;

import java.util.List;
import java.util.ArrayList;
import model.Animal;
import view.Atendente;

public class Bicharada {
	List<Animal> listaAnimal;
	
	public Bicharada() {
		listaAnimal = new ArrayList<>();
	}
	
	public void gerenciarSistema(int opcao, Atendente atendente) {
		
		switch(opcao) {
		case 1 -> {
			String nome = atendente.animalNome();
			String especie = atendente.animalEspecie();
			String raca = atendente.animalRaca();
			int idade = atendente.animalIdade();
			
			Animal animal = new Animal(nome, especie, raca, idade);
			listaAnimal.add(animal);
		}
		
		case 2 ->{
			if (listaAnimal.isEmpty()) {
				System.out.println("Nenhum animal cadastrado no sistema!");
			} else {
				for (Animal animal : listaAnimal) {
					atendente.visualizarAnimal(animal);
				}
			}
		}
		
		case 3 -> {
			String nomeAnimalRemovido = atendente.removerAnimal();
			boolean removido = false;
		}
		}
		
	}
	
}
