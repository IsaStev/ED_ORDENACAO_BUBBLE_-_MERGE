package controller;
import br.edu.fatec.ordenacao.MergeSort;

public class Vetor3 {
	
	    public void resolver() {
	        MergeSort ms = new MergeSort();
	        int[] vetor = {101, 102, 103, 125, 124, 123, 104, 105, 106, 122};
	        
	        System.out.println("Exercicio 3: Ordenacao Merge Sort:");
	        ms.ordena(vetor, 0, vetor.length - 1);
	        exibir(vetor);
	    }

	    private void exibir(int[] v) {
	        for (int i : v) System.out.print(i + " ");
	        System.out.println("\n");
	    }
}