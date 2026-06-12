package main.java.imc;

/**
 * Classe utilitária para cálculos matemáticos.
 * Demonstra o uso de métodos estáticos e recursão.
 */
public class CalculadoraRecursiva {

    /**
     * Calcula a potência de um número utilizando recursividade, sem depender
     * da biblioteca Math.pow().
     * * @param base     O número base (ex: a altura do usuário).
     * @param expoente O expoente (ex: 2, para calcular o quadrado da altura).
     * @return O resultado da potência.
     */
    public static double potencia(double base, int expoente) {
        // Caso-base: a condição de parada da recursão
        if (expoente == 0) {
            return 1;
        }
        
        // Tratamento rápido para evitar problemas se o expoente for negativo
        if (expoente < 0) {
            return 1 / potencia(base, -expoente);
        }
        
        // Passo recursivo: multiplica a base por ela mesma diminuindo o expoente
        return base * potencia(base, expoente - 1);
    }
}