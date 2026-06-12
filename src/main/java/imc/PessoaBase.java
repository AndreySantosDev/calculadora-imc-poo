package main.java.imc;

/**
 * Classe abstrata que serve de base estrutural para as pessoas no sistema.
 * Demonstra a aplicação de herança e o uso do modificador 'protected'.
 */
public abstract class PessoaBase {

    // Atributos protegidos: garantem que apenas esta classe e as suas subclasses
    // (como a futura classe Pessoa) tenham acesso direto a eles.
    protected String nome;
    protected int idade;

    /**
     * Construtor da classe base para inicializar os atributos comuns.
     * * @param nome  O nome da pessoa.
     * @param idade A idade da pessoa.
     */
    public PessoaBase(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Métodos Getters concretos (já implementados) para encapsulamento básico de leitura
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    /**
     * Método abstrato.
     * Não possui corpo (código) aqui. Qualquer classe que herde de PessoaBase
     * será obrigada a criar a lógica para este método.
     */
    public abstract void exibirPerfil();
}