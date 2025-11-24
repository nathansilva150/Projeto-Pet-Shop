package view;

import java.util.Scanner;
import model.Animal;

public class Atendente {
	Scanner leia;
	
	public Atendente() {
		leia = new Scanner(System.in);
	}
	
	public int menuPrincipal() {
		System.out.println("\n======< Menu principal: Animal >======");
		System.out.println("| 1 - Cadastrar um animal novo       |");
		System.out.println("| 2 - Listar todos os animais        |");
		System.out.println("| 3 - Remover um animal              |");
		System.out.println("| 4 - Buscar um animal               |");
		System.out.println("| 0 - Sair do programa               |");
		System.out.println("======================================");
		System.out.print("\nEscolha uma opção: ");
		int escolha = leia.nextInt();
		leia.nextLine();
		return escolha;
	}
	
	public String animalNome() {
		System.out.print("Digite o nome do animal: ");
		return leia.nextLine();
	}
	
	public String animalEspecie() {
		System.out.print("Digite a espécie do animal: ");
		return leia.nextLine();
	}
	
	public String animalRaca() {
		System.out.print("Digite a raça do animal: ");
		return leia.nextLine();
	}
	
	public int animalIdade() {
		System.out.print("Digite a idade do animal: ");
		return leia.nextInt();
	}
	
	public void visualizarAnimal(Animal animal) {
		System.out.println("---");
		System.out.println("Nome: " + animal.getNome());
		System.out.println("Espécie: " + animal.getEspecie());
		System.out.println("Raça: " + animal.getRaca());
		System.out.println("Idade: " + animal.getIdade() + " ano(s)");
	}
	
	public String removerAnimal() {
		System.out.print("Digite o nome do animal que deseja remover: ");
		return leia.nextLine();
	}
	
	public void visualizarAnimalRemovido(String nomeAnimalRemovido) {
		System.out.println("O animal '" + nomeAnimalRemovido + "' foi removido do sistema!");
	}
	
	public String buscarAnimal() {
		System.out.print("Digite o nome do animal que deseja buscar: ");
		return leia.nextLine();
	}
	
	public void visualizarAnimalBuscado(String nomeAnimalBuscado, Animal animal) {
		System.out.println("Resultado da pesquisa: ");
		System.out.println("Nome: " + animal.getNome());
		System.out.println("Espécie: " + animal.getEspecie());
		System.out.println("Raça: " + animal.getRaca());
		System.out.println("Idade: " + animal.getIdade() + " ano(s)");
	}
	
}
