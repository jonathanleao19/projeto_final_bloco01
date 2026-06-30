package perfumaria.model;

public abstract class Produto {
	
	private int id;
	private String nome;
	private double preco;
	private int tipo;
	
	public Produto(int id, String nome, double preco, int tipo) {
		this.id = id;
		this.nome = nome;
		this.preco = preco;
		this.tipo = tipo;
	}
	
	public void visualizar() {
		System.out.println("ººººººººººººººººººººººººººººººººººººººººº");
        System.out.println("            DADOS DO PRODUTO             ");
        System.out.println("ººººººººººººººººººººººººººººººººººººººººº");
        System.out.println("ID do Produto: " + this.id);
        System.out.println("Nome: " + this.nome);
        System.out.println("Preço: R$ " + this.preco);
        System.out.println("Tipo: " + this.tipo);
	
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public int getTipo() {
		return tipo;
	}

	public void setTipo(int tipo) {
		this.tipo = tipo;
	}
	
	
}
