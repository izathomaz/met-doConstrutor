package metodo_construtor;

public class Pessoa2 {

	private String nome;
	private int idade;

	/* exemplo de sobrecarga */
	public Pessoa2() {
		nome = "Não informado!";
		idade = 0;
	}

	public Pessoa2(String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
	}
}
