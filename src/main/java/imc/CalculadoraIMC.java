package main.java.imc;

/**
 * Interface que define o contrato obrigatório para qualquer classe que
 * assuma a responsabilidade de calcular e classificar o IMC.
 * Garante o pilar da Abstração na nossa arquitetura.
 */
public interface CalculadoraIMC {

    /**
     * Assinatura do método para calcular o IMC.
     * * @param peso   O peso do usuário em quilogramas (kg).
     * @param altura A altura do usuário em metros (m).
     * @return O valor numérico do IMC calculado.
     */
    double calcularIMC(double peso, double altura);

    /**
     * Assinatura do método para classificar o IMC baseado no valor calculado.
     * * @param imc O valor numérico do IMC.
     * @return Uma String contendo a classificação (ex: "Peso Normal", "Sobrepeso").
     */
    String classificarIMC(double imc);
}