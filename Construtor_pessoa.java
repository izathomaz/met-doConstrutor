package metodo_construtor;

public class Construtor_pessoa {

	public static void main(String[] args) {

		Pessoa pessoa1 = new Pessoa();
		pessoa1.setNome("Ronaldo");
		pessoa1.setIdade(47);
		System.out.println(pessoa1.getNome()+ "sua idade é: " + pessoa1.getIdade());

		System.out.println("----------------");
		Pessoa pessoa2 = new Pessoa ("Messi", 38);
		System.out.println("Seu nome é: " + pessoa2.getNome());
		
		
		System.out.println("----------------");
		Pessoa pessoa3 = new Pessoa("CR7", 40);
		System.out.println("Seu nome é: " + pessoa3.getNome());
		
		
		System.out.println("----------------");
		Pessoa pessoa4 = new Pessoa("Justin", 31);
		System.out.println("Sua idade é: " +pessoa4.getIdade());

	}

}
