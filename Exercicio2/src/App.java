import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner entrada = new Scanner(System.in);

        int escolha = 0;

        while (escolha != 2) {

            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Encerrar");

            escolha = entrada.nextInt();
            entrada.nextLine();

            if (escolha == 1) {

                System.out.println("Digite o nome do aluno");
                String nome = entrada.nextLine();

                System.out.println("Digite a idade");
                int idade = entrada.nextInt();

                System.out.println("Digite a coragem");
                int coragem = entrada.nextInt();

                System.out.println("Digite a inteligência");
                int inteligencia = entrada.nextInt();

                System.out.println("Digite a ambição");
                int ambicao = entrada.nextInt();

                System.out.println("Digite a lealdade");
                int lealdade = entrada.nextInt();

                System.out.println("Digite a estratégia");
                int estrategia = entrada.nextInt();

                System.out.println("Digite a criatividade");
                int criatividade = entrada.nextInt();
                entrada.nextLine();

                try {

                    Aluno aluno = new Aluno(nome, idade, coragem, inteligencia, ambicao, lealdade, estrategia,
                            criatividade);

                    aluno.calcularCasa();

                    System.out.println("------------");
                    aluno.exibirInformacoes();
                    System.out.println("------------");

                } catch (ValorInvalidoException e) {

                    System.out.println(e.getMessage());
                }
            }

            else if (escolha == 2) {
                System.out.println("Encerrando programa");
            }

            else {
                System.out.println("Escolha inválida");
            }
        }

        entrada.close();
    }

}
