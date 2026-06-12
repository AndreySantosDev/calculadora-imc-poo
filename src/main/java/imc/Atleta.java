package main.java.imc;

/**
 * Classe Atleta que estende a classe Pessoa.
 * Demonstra herança de três níveis (PessoaBase -> Pessoa -> Atleta) 
 * e aplicação prática do Polimorfismo.
 */
public class Atleta extends Pessoa {

    // Atributo específico do atleta
    private String esporte;

    /**
     * Construtor da classe Atleta.
     * Repassa os dados básicos para a superclasse (Pessoa) e inicializa o esporte.
     */
    public Atleta(String nome, int idade, double peso, double altura, String esporte) {
        super(nome, idade, peso, altura); // Chama o construtor da classe Pessoa
        this.esporte = esporte;
    }

    public String getEsporte() {
        return esporte;
    }

    /**
     * POLIMORFISMO: Sobrescrevendo o método de classificação do IMC.
     * Atletas possuem maior massa magra (músculos), logo, os limites de IMC são maiores
     * para serem considerados no "peso normal".
     */
    @Override
    public String classificarIMC(double imc) {
        if (imc < 20.0) return "Abaixo do peso (Perfil Atleta)";
        if (imc < 26.9) return "Peso normal (Perfil Atleta)";
        if (imc < 31.9) return "Sobrepeso (Perfil Atleta)";
        return "Obesidade (Perfil Atleta)";
    }

    /**
     * Sobrescrevendo o método exibirPerfil para incluir a modalidade esportiva,
     * reaproveitando o comportamento da classe pai através do 'super'.
     */
    @Override
    public void exibirPerfil() {
        super.exibirPerfil(); // Chama a exibição original da Pessoa
        System.out.println("Modalidade: " + esporte + " (Atleta)");
    }
}