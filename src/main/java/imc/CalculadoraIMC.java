package imc;


// Aqui vou definir o "contrato obrigatório" para qualquer classe que queira usar e
//assumir essa responsabilidade de calcular e classificar o IMC. Creio que dessa forma
//estamos utilizando abstração no projeto.

public interface CalculadoraIMC {

    // Aqui é onde a gente cria a função pra calcular o imc
    // Tem que colocar o peso e a altura da pessoa entre os parênteses
    // Aí no final ele devolve o resultado da conta do imc
    double calcularIMC(double peso, double altura);

    // essa função serve pra falar em qual categoria o imc tá
// a gente passa o número do imc que deu antes
// e aí ela devolve um texto escrito se a pessoa tá com "peso normal" ou "sobrepeso"
    String classificarIMC(double imc);
}