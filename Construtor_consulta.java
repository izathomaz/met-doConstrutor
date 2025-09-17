package metodo_construtor;

public class Construtor_consulta {

	public static void main(String[] args) {

		Consulta paciente1 = new Consulta();
		paciente1.setNome("Bia");
		paciente1.setData("12/10");
		System.out.println(paciente1.getNome() + "a data de sua consulta é: " + paciente1.getData());

		System.out.println("----------------");
		Consulta dentista = new Consulta();
		paciente1.setNome("Mavy");
		System.out.println("Seu nome é: " + dentista.getNome());

		System.out.println("----------------");
		Consulta paciente2 = new Consulta();
		paciente2.setData("13/10");
		System.out.println("a data de sua consulta é: " + paciente2.getData());

	}

}
