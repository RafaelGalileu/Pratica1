import java.text.Normalizer;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Aluno {

    private String nome;
    private String sobrenome;
    private LocalDate dataNascimento;
    private String codigoMatricula;
    private int coragem;
    private int inteligencia;
    private int ambicao;
    private int lealdade;
    private int estrategia;
    private int criatividade;
    private Casa casa;

    public Aluno(String nome, String sobrenome, LocalDate dataNascimento, int coragem, int inteligencia,
            int ambicao, int lealdade, int estrategia, int criatividade) throws ValorInvalidoException {

        if (nome == null || nome.trim().isEmpty()) {

            throw new ValorInvalidoException("Nome inválido");
        }

        if (sobrenome == null || sobrenome.trim().isEmpty()) {

            throw new ValorInvalidoException("Sobrenome inválido");
        }

        if (dataNascimento == null || dataNascimento.isAfter(LocalDate.now())) {

            throw new ValorInvalidoException("Data de nascimento inválida");
        }

        if (coragem < 0 || inteligencia < 0 || ambicao < 0 || lealdade < 0 || estrategia < 0 || criatividade < 0) {

            throw new ValorInvalidoException("As características não podem ser negativas");
        }

        this.nome = padronizar(nome);
        this.sobrenome = padronizar(sobrenome);
        this.dataNascimento = dataNascimento;
        this.coragem = coragem;
        this.inteligencia = inteligencia;
        this.ambicao = ambicao;
        this.lealdade = lealdade;
        this.estrategia = estrategia;
        this.criatividade = criatividade;
    }

    public int calcularIdade() {

        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }

    public boolean verificarMaioridadeMagica() {

        return calcularIdade() >= 17;
    }

    public String formatarCasa() {

        if (casa == null) {

            return "SEM CASA";
        }

        return casa.getNome().toUpperCase();
    }

    public String gerarNomeUsuario() {

        String login = nome.substring(0, 1) + sobrenome.replace(" ", "");

        return removerAcentos(login).toLowerCase();
    }

    public String gerarCodigoMatricula(int posicao) {

        String iniciais = "";
        String[] palavras = (nome + " " + sobrenome).split(" ");

        for (String palavra : palavras) {

            iniciais = iniciais + palavra.substring(0, 1);
        }

        return removerAcentos(iniciais).toUpperCase() + "-" + LocalDate.now().getYear() + "-"
                + String.format("%02d", posicao);
    }

    public boolean verificarCasa(String nomeCasa) {

        Casa procurada = Casa.buscar(nomeCasa);

        return procurada != null && procurada == casa;
    }

    public boolean verificarPresencaPalavra(String palavra) {

        if (palavra == null || palavra.trim().isEmpty()) {

            return false;
        }

        String sobrenomeSimples = removerAcentos(sobrenome).toLowerCase();
        String procurada = removerAcentos(palavra.trim()).toLowerCase();

        return sobrenomeSimples.contains(procurada);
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

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Nome: " + nome + " " + sobrenome);
        System.out.println("Usuário: " + gerarNomeUsuario());
        System.out.println("Matrícula: " + codigoMatricula);
        System.out.println("Data de nascimento: " + dataNascimento.format(formato));
        System.out.println("Idade: " + calcularIdade());

        if (verificarMaioridadeMagica()) {

            System.out.println("Maioridade mágica: Sim");
        } else {

            System.out.println("Maioridade mágica: Não");
        }

        System.out.println("Coragem: " + coragem);
        System.out.println("Inteligência: " + inteligencia);
        System.out.println("Ambição: " + ambicao);
        System.out.println("Lealdade: " + lealdade);
        System.out.println("Estratégia: " + estrategia);
        System.out.println("Criatividade: " + criatividade);
        System.out.println("Casa: " + formatarCasa());
    }

    private String padronizar(String texto) {

        String[] palavras = texto.trim().split("\\s+");
        String resultado = "";

        for (String palavra : palavras) {

            if (!resultado.isEmpty()) {

                resultado = resultado + " ";
            }

            resultado = resultado + palavra.substring(0, 1).toUpperCase() + palavra.substring(1).toLowerCase();
        }

        return resultado;
    }

    private String removerAcentos(String texto) {

        return Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getCodigoMatricula() {
        return codigoMatricula;
    }

    public void setCodigoMatricula(String codigoMatricula) {
        this.codigoMatricula = codigoMatricula;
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
        return "Aluno [nome=" + nome + ", sobrenome=" + sobrenome + ", dataNascimento=" + dataNascimento
                + ", codigoMatricula=" + codigoMatricula + ", coragem=" + coragem + ", inteligencia=" + inteligencia
                + ", ambicao=" + ambicao + ", lealdade=" + lealdade + ", estrategia=" + estrategia
                + ", criatividade=" + criatividade + ", casa=" + casa + "]";
    }

}
