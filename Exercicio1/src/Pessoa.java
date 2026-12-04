public class Pessoa {

    private String nome;
    private String sobrenome;
    private int idade;
    private double altura;
    private double peso;
    private double imc;

    public Pessoa(String nome, String sobrenome, int idade, double altura, double peso)
            throws ValorInvalidoException {

        if (altura <= 0) {

            throw new ValorInvalidoException("Altura inválida");
        }

        if (peso <= 0) {

            throw new ValorInvalidoException("Peso inválido");
        }

        this.nome = nome;
        this.sobrenome = sobrenome;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
    }

    public void calculaIMC() {

        imc = peso / (altura * altura);
    }

    public String informaObesidade() {

        if (imc < 18.5) {

            return "Abaixo do peso";
        } else if (imc < 25) {

            return "Peso normal";
        } else if (imc < 30) {

            return "Sobrepeso";
        } else if (imc < 35) {

            return "Obesidade grau 1";
        } else if (imc < 40) {

            return "Obesidade grau 2";
        } else {

            return "Obesidade grau 3";
        }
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

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getImc() {
        return imc;
    }

    public void setImc(double imc) {
        this.imc = imc;
    }

    @Override
    public String toString() {
        return "Pessoa [nome=" + nome + ", sobrenome=" + sobrenome + ", idade=" + idade + ", altura=" + altura
                + ", peso=" + peso + ", imc=" + imc + "]";
    }

}
