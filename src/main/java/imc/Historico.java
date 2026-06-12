package main.java.imc;

/**
 * Classe que representa um registro único no histórico.
 * Guarda as informações essenciais de um cálculo de IMC feito.
 */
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
        // Formata o IMC para ter apenas duas casas decimais
        System.out.println("Nome: " + nome + " | IMC: " + String.format("%.2f", imc) + " | Class: " + classificacao);
    }
}