package main.java.imc;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Ponto de entrada da aplicação.
 * Orquestra o menu CLI, leitura de dados, instanciação de objetos e tratamento de erros.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemaIMC sistema = new SistemaIMC(); // Composição em ação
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
                scanner.nextLine(); // Limpa o "Enter" (buffer) que sobrou da leitura do número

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
                        scanner.nextLine(); // Limpa o buffer novamente

                        Pessoa pessoa; // Declaramos a variável do tipo base

                        if (opcao == 2) {
                            System.out.print("Digite a modalidade esportiva: ");
                            String esporte = scanner.nextLine();
                            // Instancia um Atleta
                            pessoa = new Atleta(nome, idade, peso, altura, esporte);
                        } else {
                            // Instancia uma Pessoa comum
                            pessoa = new Pessoa(nome, idade, peso, altura);
                        }

                        // Invocando a função recursiva do Passo 9 só para mostrar que ela funciona!
                        double alturaQuadrado = CalculadoraRecursiva.potencia(altura, 2);
                        System.out.println("\n[Info] Altura ao quadrado calculada via recursão: " + String.format("%.2f", alturaQuadrado));

                        // Cálculo e classificação do IMC
                        double imc = pessoa.calcularIMC(peso, altura);
                        String classificacao = pessoa.classificarIMC(imc);

                        // Exibe o perfil (o Java sabe automaticamente se vai usar o da Pessoa ou do Atleta por causa do Polimorfismo)
                        System.out.println();
                        pessoa.exibirPerfil();
                        System.out.println("Resultado do IMC: " + String.format("%.2f", imc) + " - " + classificacao);

                        // Registra no nosso histórico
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
                // Captura erro se o usuário digitar letras no lugar de números
                System.out.println("\n[Erro de Digitação] Você inseriu um texto onde deveria ser um número.");
                System.out.println("Dica: Se a sua altura ou peso tem casas decimais, tente usar a vírgula (ex: 1,75) dependendo da linguagem do seu sistema.");
                scanner.nextLine(); // Esvazia o buffer com a entrada errada para não gerar loop infinito
            } catch (EntradaInvalidaException e) {
                // Captura a nossa exceção customizada (peso ou altura menores ou iguais a zero)
                System.out.println("\n[Erro de Validação] " + e.getMessage());
            } catch (Exception e) {
                // Um "pega-tudo" de segurança para garantir que o programa não caia por outro motivo bizarro
                System.out.println("\n[Erro Inesperado] Ocorreu uma falha: " + e.getMessage());
                scanner.nextLine(); // Limpa o buffer
            }
        }
        
        scanner.close(); // Boa prática: fechar o scanner ao final do programa
    }
}