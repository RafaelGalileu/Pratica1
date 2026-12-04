public class Aluno {

    private String nome;
    private int idade;
    private int coragem;
    private int inteligencia;
    private int ambicao;
    private int lealdade;
    private int estrategia;
    private int criatividade;
    private Casa casa;

    public Aluno(String nome, int idade, int coragem, int inteligencia, int ambicao, int lealdade, int estrategia,
            int criatividade) throws ValorInvalidoException {

        if (idade <= 0) {

            throw new ValorInvalidoException("Idade inválida");
        }

        if (coragem < 0 || inteligencia < 0 || ambicao < 0 || lealdade < 0 || estrategia < 0 || criatividade < 0) {

            throw new ValorInvalidoException("As características não podem ser negativas");
        }

        this.nome = nome;
        this.idade = idade;
        this.coragem = coragem;
        this.inteligencia = inteligencia;
        this.ambicao = ambicao;
        this.lealdade = lealdade;
        this.estrategia = estrategia;
        this.criatividade = criatividade;
    }

    public void calcularCasa() {

        double grifinoria = (2 * coragem) + lealdade;
        double sonserina = (2 * ambicao) + estrategia;
        double corvinal = (2 * inteligencia) + criatividade;
        double lufaLufa = ((2 * lealdade) + coragem) / 3.0;

        double maior = grifinoria;
        Casa escolhida = Casa.GRIFINORIA;

        if (sonserina > maior) {

            maior = sonserina;
            escolhida = Casa.SONSERINA;
        }

        if (corvinal > maior) {

            maior = corvinal;
            escolhida = Casa.CORVINAL;
        }

        if (lufaLufa > maior) {

            maior = lufaLufa;
            escolhida = Casa.LUFA_LUFA;
        }

        setCasa(escolhida);
    }

    public void exibirInformacoes() {

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Coragem: " + coragem);
        System.out.println("Inteligência: " + inteligencia);
        System.out.println("Ambição: " + ambicao);
        System.out.println("Lealdade: " + lealdade);
        System.out.println("Estratégia: " + estrategia);
        System.out.println("Criatividade: " + criatividade);

        if (casa == null) {

            System.out.println("Casa: ainda não selecionada");
        } else {

            System.out.println("Casa: " + casa);
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public int getCoragem() {
        return coragem;
    }

    public void setCoragem(int coragem) {
        this.coragem = coragem;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public void setInteligencia(int inteligencia) {
        this.inteligencia = inteligencia;
    }

    public int getAmbicao() {
        return ambicao;
    }

    public void setAmbicao(int ambicao) {
        this.ambicao = ambicao;
    }

    public int getLealdade() {
        return lealdade;
    }

    public void setLealdade(int lealdade) {
        this.lealdade = lealdade;
    }

    public int getEstrategia() {
        return estrategia;
    }

    public void setEstrategia(int estrategia) {
        this.estrategia = estrategia;
    }

    public int getCriatividade() {
        return criatividade;
    }

    public void setCriatividade(int criatividade) {
        this.criatividade = criatividade;
    }

    public Casa getCasa() {
        return casa;
    }

    public void setCasa(Casa casa) {
        this.casa = casa;
    }

    @Override
    public String toString() {
        return "Aluno [nome=" + nome + ", idade=" + idade + ", coragem=" + coragem + ", inteligencia=" + inteligencia
                + ", ambicao=" + ambicao + ", lealdade=" + lealdade + ", estrategia=" + estrategia
                + ", criatividade=" + criatividade + ", casa=" + casa + "]";
    }

}
