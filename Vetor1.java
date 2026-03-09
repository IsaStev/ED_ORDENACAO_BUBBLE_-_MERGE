package controller;

import br.edu.fatec.ordenacao.MergeSort;

public class Vetor1 {
    public void resolver() {
        MergeSort ms = new MergeSort();
        int[] vetor = {74, 20, 74, 87, 81, 16, 25, 99, 44, 58};
        
        System.out.println("Exercicio 1: Ordenacao Merge Sort:");
        ms.ordena(vetor, 0, vetor.length - 1);
        exibir(vetor);
    }

    private void exibir(int[] v) {
        for (int i : v) System.out.print(i + " ");
        System.out.println("\n");
    }
}