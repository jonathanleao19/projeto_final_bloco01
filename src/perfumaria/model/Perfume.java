package perfumaria.model;

//Herança
public class Perfume extends Produto{

	private String fragrancia;

    // CONSTRUTOR
    public Perfume(int id, String nome, double preco, int tipo, String fragrancia) {
        super(id, nome, preco, tipo);
        this.fragrancia = fragrancia;
    }

    
    public String getFragrancia() {
		return fragrancia;
	}


	public void setFragrancia(String fragrancia) {
		this.fragrancia = fragrancia;
	}

	//Polimorfismo
    @Override
    public void visualizar() {
        super.visualizar(); // Roda o visualizar da mãe (mostra ID, Nome, Preço, Tipo)
        System.out.println("Fragrância: " + this.fragrancia);
        System.out.println("ººººººººººººººººººººººººººººººººººººººººº");
    }

}

