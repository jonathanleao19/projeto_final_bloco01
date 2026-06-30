package perfumaria.controller;

import java.util.ArrayList;
import java.util.Optional;

import perfumaria.model.Produto;
import perfumaria.repository.ProdutoRepository;

public class ProdutoController implements ProdutoRepository {

	// Criação da Collection
	private ArrayList<Produto> listaProduto = new ArrayList<Produto>();
	int idAutomatico = 0;
	
	@Override
	public void procurarPorId(int id) {
		Optional<Produto> perfume = buscarNaCollectionId(id);

		if (perfume.isPresent())
			perfume.get().visualizar();
		else
			System.out.printf("\nO perfume com ID %d não foi encontrado!\n", id);
	}

	@Override
	public void listarTodos() {
		if (listaProduto.isEmpty()) {
			System.out.println("\nO estoque de perfumes está vazio!");
		} else {
			for (var perfume : listaProduto) {
				perfume.visualizar();
			}
		}
	}

	@Override
	public void cadastrar(Produto produto) {
		idAutomatico++; // Gera um ID automático novo (1, 2, 3...)
		produto.setId(idAutomatico); // Insere o ID gerado dentro do perfume
		listaProduto.add(produto); 
		System.out.printf("\nO Perfume '%s' foi cadastrado com sucesso com o ID %d!\n", produto.getNome(), produto.getId());
	}

	@Override
	public void atualizar(Produto produto) {
		Optional<Produto> buscaPerfume = buscarNaCollectionId(produto.getId());

		if (buscaPerfume.isPresent()) {
			// Acha a posição do perfume antigo na lista e joga os dados atualizados por cima
			listaProduto.set(listaProduto.indexOf(buscaPerfume.get()), produto);
			System.out.printf("\nO perfume ID %d foi atualizado com sucesso!\n", produto.getId());
		} else {
			System.out.printf("\nO perfume ID %d não foi encontrado para atualizar!\n", produto.getId());
		}
	}

	@Override
	public void deletar(int id) {
		Optional<Produto> perfume = buscarNaCollectionId(id);

		if (perfume.isPresent()) {
			listaProduto.remove(perfume.get());
			System.out.printf("\nO perfume %d foi excluído com sucesso!\n", id);
		} else {
			System.out.printf("\nO perfume %d não foi encontrado para deletar!\n", id);
		}
	}

	// MÉTODO AUXILIAR: Obrigatório para vasculhar a lista e achar um perfume pelo ID
	public Optional<Produto> buscarNaCollectionId(int id) {
		for (Produto p : listaProduto) {
			if (p.getId() == id) {
				return Optional.of(p); // 
			}
		}
		return Optional.empty(); // Devolve vazio se não encontrar o ID digitado
	}
}