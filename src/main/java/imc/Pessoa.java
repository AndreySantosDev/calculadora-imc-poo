package main.java.imc;

/**
 * Classe concreta Pessoa.
 * Herda as características de PessoaBase e assina o contrato de CalculadoraIMC.
 */
public class Pessoa extends PessoaBase implements CalculadoraIMC {

    // Atributos privados: blindando os dados (Encapsulamento)
    private double peso;
    private double altura;

    /**
     * Construtor da classe Pessoa.
     * Repassa nome e idade para a superclasse e usa os setters para validar peso e altura.
     */
    public Pessoa(String nome, int idade, double peso, double altura) {
        super(nome, idade); // Chama o construtor da PessoaBase
        setPeso(peso);      // Usamos o setter no construtor para garantir a validação!
        setAltura(altura);
    }

    // Getters
    public double getPeso() {
        return peso;
    }

    public double getAltura() {
        return altura;
    }

    // Setters com regra de negócio (Validação)
    public void setPeso(double peso) {
        if (peso <= 0) {
            // Dispara a nossa exceção customizada do Passo 2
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

    /**
     * Implementação obrigatória da interface CalculadoraIMC.
     */
    @Override
    public double calcularIMC(double peso, double altura) {
        // Cálculo básico. No futuro, vamos integrar aquela função recursiva aqui!
        return peso / (altura * altura);
    }

    /**
     * Implementação obrigatória da interface CalculadoraIMC.
     */
    @Override
    public String classificarIMC(double imc) {
        if (imc < 18.5) return "Abaixo do peso";
        if (imc < 24.9) return "Peso normal";
        if (imc < 29.9) return "Sobrepeso";
        return "Obesidade";
    }

    /**
     * Implementação obrigatória do método abstrato da PessoaBase.
     */
    @Override
    public void exibirPerfil() {
        System.out.println("--- Perfil ---");
        // 'nome' e 'idade' vêm da classe pai porque são 'protected'
        System.out.println("Nome: " + nome + " | Idade: " + idade + " anos");
        System.out.println("Peso: " + peso + " kg | Altura: " + altura + " m");
    }
}