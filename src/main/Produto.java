package main;

public class Produto {
	String nome;
	int quantidade;
	double preco;
	
	public Produto(String nome, int quantidade, double preco) {
		this.nome = nome;
		this.quantidade = quantidade;
		this.preco = preco;
		  
	}
	
	public void mostrarProduto(int indice) {
		System.out.println(indice+" - " + nome + 
				" | Qtd: "+ quantidade +
				" | Preco: R$ "+ preco);
		
	}

}


