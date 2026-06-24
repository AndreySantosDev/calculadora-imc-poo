package imc;

// Esse arquivo aqui é pra guardar uma linha só da lista de histórico
// Ele salva só os dados principais de quando a pessoa calculou o imc
public class Historico {
    private String nome;
    private double imc;
    private String classificacao;

    public Historico(String nome, double imc, String classificacao) {
        this.nome = nome;
        this.imc = imc;
        this.classificacao = classificacao;
    }

    public void exibirRegistro() {
        // Deixa o número do imc bonitinho só com dois números depois da vírgula
        System.out.println("Nome: " + nome + " | IMC: " + String.format("%.2f", imc) + " | Class: " + classificacao);
    }
}