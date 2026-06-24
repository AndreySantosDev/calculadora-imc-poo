package imc; // Não posso esquecer de mudar o nome do package pro mesmo nome que coloquei na pasta do projeto, senão vai dar erro

// Criei um erro meu mesmo pra quando o usuário digitar alguma besteira no programa
// ele possar puxar as coisas daquele RuntimeException pro código não parar do nada quando tiver rodando
public class EntradaInvalidaException extends RuntimeException {

// Esse é o construtor que puxa a mensagem pra avisar qual foi a besteira que o usuário fez
// Dá pra passar o texto explicando o erro (tipo "não pode colocar peso menor ou igual a zero")
    public EntradaInvalidaException(String mensagem) {
        //Chama o super pra mandar essa mensagem lá pro pai de todos (o RuntimeException)
        super(mensagem);
    }
}