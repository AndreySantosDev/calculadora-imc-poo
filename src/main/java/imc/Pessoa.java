package imc;

// Esse arquivo é a classe Pessoa normal que puxa tudo da PessoaBase
// e é obrigado a seguir as regras daquela outra interface da CalculadoraIMC
public class Pessoa extends PessoaBase implements CalculadoraIMC {

    // Variáveis trancadas com private pra ninguém de fora mexer direto nelas e dar ruim nos dados (encapsulamento)
    private double peso;
    private double altura;

    // Esse é o construtor da Pessoa que joga o nome e a idade lá pro pai (a superclasse)
// e usa os setters pra conferir se o peso e a altura tão certos e não deixar passar valor errado
    public Pessoa(String nome, int idade, double peso, double altura) {
        super(nome, idade); // Chama o construtor da classe pai pra já preencher o básico que toda pessoa tem
        setPeso(peso);      // Usa o próprio método set aqui dentro do construtor pra passar pelo filtro e não deixar salvar dado inválido
        setAltura(altura);
    }

    // Getters
    public double getPeso() {
        return peso;
    }

    public double getAltura() {
        return altura;
    }

    // Métodos set que servem como porteiro, só deixam mudar o valor se passar nas regras (validação)
    public void setPeso(double peso) {
        if (peso <= 0) {
            // Joga na tela aquele erro customizado que a gente criou lá no passo 2 se alguma coisa der errado
            throw new EntradaInvalidaException("Erro: O peso precisa ser maior que zero!");
        }
        this.peso = peso;
    }

    public void setAltura(double altura) {
        if (altura <= 0) {
            throw new EntradaInvalidaException("Erro: A altura precisa ser maior que zero!");
        }
        this.altura = altura;
    }

    // Aqui a gente é obrigado a colocar o código que faz a conta do imc porque "prometeu" lá na interface CalculadoraIMC
    @Override
    public double calcularIMC(double peso, double altura) {
        // Faz a conta simples por enquanto, mas depois a gente vai enfiar aquela função recursiva bem aqui no meio
        return peso / (altura * altura);
    }

    // aqui a gente é obrigado a colocar o código que faz a conta do imc porque "prometeu", como no outro caso, lá na interface CalculadoraIMC
    @Override
    public String classificarIMC(double imc) {
        if (imc < 18.5) return "Abaixo do peso";
        if (imc < 24.9) return "Peso normal";
        if (imc < 29.9) return "Sobrepeso";
        return "Obesidade";
    }

    // Aqui a gente é obrigado a escrever o código do método que o pai (PessoaBase) deixou só prometido como abstrato
    @Override
    public void exibirPerfil() {
        System.out.println("--- Perfil ---");
        // O nome e a idade a gente consegue pegar direto do pai porque eles foram guardados como protected lá na outra classe
        System.out.println("Nome: " + nome + " | Idade: " + idade + " anos");
        System.out.println("Peso: " + peso + " kg | Altura: " + altura + " m");
    }
}