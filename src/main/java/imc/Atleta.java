package imc;

// classe Atleta 
public class Atleta extends Pessoa {

    // um atributo do atleta
    private String esporte;

    // construtor do Atleta
    public Atleta(String nome, int idade, double peso, double altura, String esporte) {
        super(nome, idade, peso, altura); // estou usando o "super" para chamar o construtor da classe Pessoa
        this.esporte = esporte;
    }

    public String getEsporte() {
        return esporte;
    }
    //agora vou usar o "Override" para mudar alguns itens sobre o cálculo do IMC
    @Override
    public String classificarIMC(double imc) {
        if (imc < 20.0) return "Abaixo do peso (Perfil Atleta)";
        if (imc < 26.9) return "Peso normal (Perfil Atleta)";
        if (imc < 31.9) return "Sobrepeso (Perfil Atleta)";
        return "Obesidade (Perfil Atleta)";
    }

    //aqui posso sobrescrever o "exibirPerfil" para poder incluir outras informações, como a modalidade esportiva
    @Override
    public void exibirPerfil() {
        super.exibirPerfil(); // nesse caso, consigo chamar o "display" original da Pessoa
        System.out.println("Modalidade: " + esporte + " (Atleta)");
    }
}