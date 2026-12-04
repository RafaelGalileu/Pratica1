import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class App {

    public static void exibirTodos(Aluno[] alunos, int total) {

        if (total == 0) {

            System.out.println("Nenhum aluno cadastrado");
        }

        for (int i = 0; i < total; i++) {

            alunos[i].exibirInformacoes();
            System.out.println("------------");
        }
    }

    public static void main(String[] args) throws Exception {

        Scanner entrada = new Scanner(System.in);

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

        Aluno alunos[] = new Aluno[10];
        int total = 0;

        int escolha = 0;

        while (escolha != 8) {

            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar todos os alunos");
            System.out.println("3 - Exibir alunos de uma casa");
            System.out.println("4 - Exibir alunos por casa");
            System.out.println("5 - Exibir alunos maiores de idade");
            System.out.println("6 - Exibir alunos menores de idade");
            System.out.println("7 - Buscar alunos por sobrenome");
            System.out.println("8 - Encerrar");

            escolha = entrada.nextInt();
            entrada.nextLine();

            if (escolha == 1) {

                if (total == 10) {

                    System.out.println("Limite de 10 alunos atingido");
                }

                else {

                    System.out.println("Digite o nome do aluno");
                    String nome = entrada.nextLine();

                    System.out.println("Digite o sobrenome do aluno");
                    String sobrenome = entrada.nextLine();

                    LocalDate dataNascimento = null;

                    do {

                        System.out.println("Digite a data de nascimento (dd/mm/aaaa)");
                        String texto = entrada.nextLine();

                        try {

                            dataNascimento = LocalDate.parse(texto.trim(), formato);

                            if (dataNascimento.isAfter(LocalDate.now())) {

                                System.out.println("Data de nascimento inválida");
                                dataNascimento = null;
                            }

                        } catch (DateTimeParseException e) {

                            System.out.println("Data de nascimento inválida");
                        }

                    } while (dataNascimento == null);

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

                        Aluno aluno = new Aluno(nome, sobrenome, dataNascimento, coragem, inteligencia, ambicao,
                                lealdade, estrategia, criatividade);

                        aluno.calcularCasa();
                        aluno.setCodigoMatricula(aluno.gerarCodigoMatricula(total + 1));

                        alunos[total] = aluno;
                        total++;

                        System.out.println("Aluno cadastrado");
                        System.out.println("Matrícula: " + aluno.getCodigoMatricula());
                        System.out.println("Casa: " + aluno.formatarCasa());

                    } catch (ValorInvalidoException e) {

                        System.out.println(e.getMessage());
                    }
                }
            }

            else if (escolha == 2) {

                exibirTodos(alunos, total);
            }

            else if (escolha == 3) {

                System.out.println("Digite a casa");
                String nomeCasa = entrada.nextLine();

                Casa casaEscolhida = Casa.buscar(nomeCasa);

                if (casaEscolhida == null) {

                    System.out.println("Casa inválida");
                }

                else {

                    int contador = 0;

                    for (int i = 0; i < total; i++) {

                        if (alunos[i].verificarCasa(nomeCasa)) {

                            alunos[i].exibirInformacoes();
                            System.out.println("------------");

                            contador++;
                        }
                    }

                    System.out.println("Total de alunos em " + casaEscolhida.getNome() + ": " + contador);
                }
            }

            else if (escolha == 4) {

                for (Casa casa : Casa.values()) {

                    System.out.println("=== " + casa.getNome().toUpperCase() + " ===");

                    int contador = 0;

                    for (int i = 0; i < total; i++) {

                        if (alunos[i].getCasa() == casa) {

                            alunos[i].exibirInformacoes();
                            System.out.println("------------");

                            contador++;
                        }
                    }

                    if (contador == 0) {

                        System.out.println("Nenhum aluno");
                    }
                }
            }

            else if (escolha == 5) {

                int contador = 0;

                for (int i = 0; i < total; i++) {

                    if (alunos[i].verificarMaioridadeMagica()) {

                        alunos[i].exibirInformacoes();
                        System.out.println("------------");

                        contador++;
                    }
                }

                if (contador == 0) {

                    System.out.println("Nenhum aluno maior de idade");
                }
            }

            else if (escolha == 6) {

                int contador = 0;

                for (int i = 0; i < total; i++) {

                    if (!alunos[i].verificarMaioridadeMagica()) {

                        alunos[i].exibirInformacoes();
                        System.out.println("------------");

                        contador++;
                    }
                }

                if (contador == 0) {

                    System.out.println("Nenhum aluno menor de idade");
                }
            }

            else if (escolha == 7) {

                System.out.println("Digite o sobrenome");
                String busca = entrada.nextLine();

                int contador = 0;

                for (int i = 0; i < total; i++) {

                    if (alunos[i].verificarPresencaPalavra(busca)) {

                        alunos[i].exibirInformacoes();
                        System.out.println("------------");

                        contador++;
                    }
                }

                if (contador == 0) {

                    System.out.println("Nenhum aluno encontrado");
                }
            }

            else if (escolha == 8) {

                System.out.println("Encerrando programa");
                System.out.println("------------");

                exibirTodos(alunos, total);
            }

            else {

                System.out.println("Escolha inválida");
            }
        }

        entrada.close();
    }

}
