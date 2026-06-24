package imc;

// Esse arquivo aqui tem umas continhas de matemática
// serve pra testar como usa aquele negócio de static 
// e também aquela parada da função ficar chamando ela mesma sem parar
public class CalculadoraRecursiva {

    // Aqui faz a conta de um número elevado ao outro
// Não pode usar aquele Math.pow do java, então a função fica chamando ela mesma pra resolver
// Tem que colocar qual é a base e qual é o expoente (tipo elevar a 2)
// e ela devolve o resultado da conta no final
    public static double potencia(double base, int expoente) {
        // Aqui é a regra pra função parar de chamar ela mesma, senão o código fica rodando pra sempre e trava tudo
        if (expoente == 0) {
            return 1;
        }
        
        // coloquei isso aqui rapidinho pra não dar pau no código se o número do expoente for negativo
        if (expoente < 0) {
            return 1 / potencia(base, -expoente);
        }
        
        // Aqui nós multiplicamos o número por ele mesmo e vai diminuindo 1 do expoente até chegar na regra de parar.
        return base * potencia(base, expoente - 1);
    }
}