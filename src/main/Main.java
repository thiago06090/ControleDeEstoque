package main;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		ArrayList<Produto> estoque = new ArrayList<>();
		
		int opcao = 0;
		
		while(opcao !=5) {
			
			
			System.out.println("\n=== CONTROLE DE ESTOQUE ===");
			System.out.println("1 - Cadastrar Produto");
			System.out.println("2 - Lisar Produto");
			System.out.println("3 - Atualizar quantidade");
			System.out.println("4 - Remover Produto");
			System.out.println("5 - Sair");
			System.out.println("Escolha: ");
			
			
			opcao = sc.nextInt();
			sc.nextLine();
			
			
			if (opcao ==1) {
				System.out.println("Nome do Produto: ");
				String nome = sc.nextLine();
				
				System.out.println("Quantidade do Produto: ");
				int quantidade = sc.nextInt();
				
				System.out.println("Preco do Produto: ");
				double preco = sc.nextDouble();
				sc.nextLine();
				
				estoque.add(new Produto(nome, quantidade, preco));
				System.out.println("Produto Cadastrado!");
				
				
				
			}
			
			else if(opcao == 2) {
				for (int i = 0; i < estoque.size(); i+=1) {
					estoque.get(i).mostrarProduto(i);
				}
			}
			
			else if(opcao == 3) {
				System.out.println("Indice do produto: ");
				int i = sc.nextInt();
				sc.nextLine();
				
				System.out.println("Nova Quantidade: ");
				int novaQtd = sc.nextInt();
				sc.nextLine();
				
				estoque.get(i).quantidade = novaQtd;
				System.out.println("Quantidade atualizada!");
				
			}
			
			else if (opcao == 4) {
				
				System.out.println("Digite o indice para remover: ");
				int i = sc.nextInt();
				sc.nextLine();
				
				estoque.remove(i);
				System.out.println("Produto Removido!");
				
			}
			
			
		}
		
		sc.close();
		System.out.println("Sistema encerrado.");
		
	}

}
