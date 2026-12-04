import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o nome");
        String nome = entrada.nextLine();

        System.out.println("Digite o sobrenome");
        String sobrenome = entrada.nextLine();

        System.out.println("Digite a idade");
        int idade = entrada.nextInt();
        entrada.nextLine();

        System.out.println("Digite a altura em metros");
        double altura = Double.parseDouble(entrada.nextLine().replace(",", "."));

        System.out.println("Digite o peso em kg");
        double peso = Double.parseDouble(entrada.nextLine().replace(",", "."));

        try {

            Pessoa pessoa = new Pessoa(nome, sobrenome, idade, altura, peso);

            pessoa.calculaIMC();

            System.out.println("------------");
            System.out.println("Nome: " + pessoa.getNome() + " " + pessoa.getSobrenome());
            System.out.println("IMC: " + String.format("%.2f", pessoa.getImc()));
            System.out.println("Faixa: " + pessoa.informaObesidade());
            System.out.println("------------");

        } catch (ValorInvalidoException e) {

            System.out.println(e.getMessage());
        }

        entrada.close();
    }

}
