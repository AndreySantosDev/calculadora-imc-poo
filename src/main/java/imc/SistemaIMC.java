package imc;

import java.util.ArrayList;
import java.util.List;

// classe que cuida de guardar todos os registros e usa composição: 
// ou seja, o SistemaIMC "tem uma" lista de histórico grudada dentro dele
public class SistemaIMC {
    
    // a lista que vai segurar os dados guardados, mostrando que uma classe tá grudada e depende da outra
    private List<Historico> registros;

    public SistemaIMC() {
        // cria a lista limpa e vazia logo de cara assim que o sistema começa a rodar
        this.registros = new ArrayList<>();
    }

   // Cria a lista limpa e vazia logo de cara assim que o sistema começa a rodar
    public void adicionarRegistro(String nome, double imc, String classificacao) {
        Historico novoRegistro = new Historico(nome, imc, classificacao);
        registros.add(novoRegistro);
    }

    // passa uma "geral" por tudo que tá salvo e mostra na tela, mas se não tiver nada, avisa que a lista tá zerada
    public void exibirHistorico() {
        System.out.println("\n=== Histórico de Cálculos ===");
        if (registros.isEmpty()) {
            System.out.println("Nenhum cálculo foi registrado ainda.");
        } else {
            // Um laco do tipo "for-each" que passa de um em um por toda a lista pra mostrar cada item na tela
            for (Historico registro : registros) {
                registro.exibirRegistro();
            }
        }
        System.out.println("=============================\n");
    }
}