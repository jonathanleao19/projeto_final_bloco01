package perfumaria.repository;

import perfumaria.model.Produto;

public interface ProdutoRepository {

	    // Assinaturas dos métodos do CRUD (O contrato que o sistema deve seguir)
	    public void procurarPorId(int id);
	    public void listarTodos();
	    public void cadastrar(Produto produto);
	    public void atualizar(Produto produto);
	    public void deletar(int id);
	}

