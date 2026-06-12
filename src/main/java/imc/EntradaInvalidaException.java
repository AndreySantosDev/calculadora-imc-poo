package main.java.imc; // Lembra-te de ajustar o 'package' consoante o nome da pasta que criaste

/**
 * Exceção personalizada para lidar com inserções inválidas do utilizador.
 * Herda de RuntimeException, sendo ideal para falhas lógicas e de validação 
 * de dados em tempo de execução.
 */
public class EntradaInvalidaException extends RuntimeException {

    /**
     * Construtor que recebe a mensagem de erro específica.
     * * @param mensagem A mensagem que detalha o motivo da entrada ser inválida 
     * (ex: "O peso não pode ser negativo ou zero.").
     */
    public EntradaInvalidaException(String mensagem) {
        // Invoca o construtor da superclasse (RuntimeException) passando a mensagem.
        super(mensagem);
    }
}