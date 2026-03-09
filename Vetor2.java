package controller;

import br.edu.fatec.ordenacao.BubbleSort;

public class Vetor2 {
	
    public void resolver() {
        BubbleSort bs = new BubbleSort();
        int[] vetor = {44, 43, 42, 41, 40, 39, 38};
        
        System.out.println("Exercicio 2: Ordenacao Bubble Sort:");
        bs.ordena(vetor);
        exibir(vetor);
    }

    private void exibir(int[] v) {
        for (int i : v) System.out.print(i + " ");
        System.out.println("\n");
    }
}