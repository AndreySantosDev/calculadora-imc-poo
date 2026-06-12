package main.java.imc;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe que gerencia os registros. 
 * Aplica o conceito de Composição: O SistemaIMC "tem um" histórico (uma lista de registros).
 */
public class SistemaIMC {
    
    // A lista que vai guardar os registros (associação estrutural / composição)
    private List<Historico> registros;

    public SistemaIMC() {
        // Inicializa a lista vazia quando o sistema é criado
        this.registros = new ArrayList<>();
    }

    /**
     * Adiciona um novo registro à lista.
     */
    public void adicionarRegistro(String nome, double imc, String classificacao) {
        Historico novoRegistro = new Historico(nome, imc, classificacao);
        registros.add(novoRegistro);
    }

    /**
     * Exibe todos os registros salvos. Se estiver vazio, avisa o usuário.
     */
    public void exibirHistorico() {
        System.out.println("\n=== Histórico de Cálculos ===");
        if (registros.isEmpty()) {
            System.out.println("Nenhum cálculo foi registrado ainda.");
        } else {
            // Um laço de repetição (for-each) para percorrer e exibir a lista
            for (Historico registro : registros) {
                registro.exibirRegistro();
            }
        }
        System.out.println("=============================\n");
    }
}