package imc;

import java.util.InputMismatchException;
import java.util.Scanner;

// Aqui é onde o programa começa a rodar de verdade
// Ele que controla o menu na tela preta, lê o que o usuário digita, cria os objetos e não deixa o programa fechar se der erro
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemaIMC sistema = new SistemaIMC(); // Aqui é onde a gente junta uma classe dentro da outra pra fazer elas trabalharem juntas
        boolean executando = true;

        System.out.println("=========================================");
        System.out.println("   BEM-VINDO À CALCULADORA DE IMC POO  ");
        System.out.println("=========================================");

        while (executando) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Calcular IMC (Pessoa Comum)");
            System.out.println("2. Calcular IMC (Atleta)");
            System.out.println("3. Ver Histórico");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                int opcao = scanner.nextInt();
                scanner.nextLine(); // Limpa a sujeira do enter que ficou presa no teclado depois de ler o número, senão o próximo input passa batido

                switch (opcao) {
                    case 1:
                    case 2:
                        System.out.print("Digite o nome: ");
                        String nome = scanner.nextLine();

                        System.out.print("Digite a idade: ");
                        int idade = scanner.nextInt();

                        System.out.print("Digite o peso (kg): ");
                        double peso = scanner.nextDouble();

                        System.out.print("Digite a altura (m): ");
                        double altura = scanner.nextDouble();
                        scanner.nextLine(); // Limpa o buffer de novo pra garantir que não vai dar ruim no próximo nextLine()

                        Pessoa pessoa; // Cria uma variável daquele tipo lá de cima que a gente usou pra começar tudo

                        if (opcao == 2) {
                            System.out.print("Digite a modalidade esportiva: ");
                            String esporte = scanner.nextLine();
                            // Cria o objeto do atleta usando o new pra ele ganhar vida na memória
                            pessoa = new Atleta(nome, idade, peso, altura, esporte);
                        } else {
                            // Cria uma pessoa normal usando o new pra colocar ela na memória
                            pessoa = new Pessoa(nome, idade, peso, altura);
                        }

                        // Chamando aquela função que fica rodando dentro dela mesma só pra testar e provar que ela tá funcionando mesmo!
                        double alturaQuadrado = CalculadoraRecursiva.potencia(altura, 2);
                        System.out.println("\n[Info] Altura ao quadrado calculada via recursão: " + String.format("%.2f", alturaQuadrado));

                        // aqui é onde faz a conta do imc com o peso e a altura e depois vê se a pessoa tá magra, gorda ou normal
                        double imc = pessoa.calcularIMC(peso, altura);
                        String classificacao = pessoa.classificarIMC(imc);

                        // mostra os dados na tela e o java descobre sozinho qual usar (se é o da pessoa comum ou do atleta) por causa daquele negócio de polimorfismo
                        System.out.println();
                        pessoa.exibirPerfil();
                        System.out.println("Resultado do IMC: " + String.format("%.2f", imc) + " - " + classificacao);

                        // joga o resultado lá dentro da nossa lista de histórico pra ficar salvo
                        sistema.adicionarRegistro(nome, imc, classificacao);
                        break;

                    case 3:
                        sistema.exibirHistorico();
                        break;

                    case 4:
                        System.out.println("Encerrando o sistema... Até logo!");
                        executando = false;
                        break;

                    default:
                        System.out.println("Erro: Opção inválida! Escolha um número de 1 a 4.");
                }

            } catch (InputMismatchException e) {
                // pega o erro se o usuário digitar letra onde era pra colocar número, aí o programa não quebra
                System.out.println("\n[Erro de Digitação] Você inseriu um texto onde deveria ser um número.");
                System.out.println("Dica: Se a sua altura ou peso tem casas decimais, tente usar a vírgula (ex: 1,75) dependendo da linguagem do seu sistema.");
                scanner.nextLine(); // joga fora o texto errado que o usuário digitou pro programa não ficar travado rodando a mesma coisa sem parar
            } catch (EntradaInvalidaException e) {
                // Captura a nossa exceção customizada (peso ou altura menores ou iguais a zero)
                System.out.println("\n[Erro de Validação] " + e.getMessage());
            } catch (Exception e) {
                // mm "pega-tudo" de segurança para garantir que o programa não caia por outro motivo bizarro
                System.out.println("\n[Erro Inesperado] Ocorreu uma falha: " + e.getMessage());
                scanner.nextLine(); // Limpa o buffer
            }
        }
        
        scanner.close(); // Boa prática: fechar o scanner ao final do programa
    }
}