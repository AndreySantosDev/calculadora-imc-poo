package imc;

// Uma classe modelo que não pode virar objeto direto, serve só de base pras outras herdarem as coisas
// Ela mostra como funciona a herança e deixa usar as variáveis direto nas classes filhas por causa do protected
public abstract class PessoaBase {

    // Atributos protegidos: garantem que apenas esta classe e as suas subclasses
    // (como a futura classe Pessoa) tenham acesso direto a eles.
    protected String nome;
    protected int idade;

    // O construtor da classe pai que serve pra receber o nome e a idade e já deixar guardado o que todo mundo tem igual
    public PessoaBase(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // métodos get prontos que só servem pra deixar os outros lerem os valores sem mexer em nada (encapsulamento de leitura)
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    // método abstrato que não tem código nenhum aqui, serve só de contrato
// quem herdar dessa classe vai ser obrigado a se virar e escrever a lógica dele
    public abstract void exibirPerfil();
}