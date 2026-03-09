package main;
import controller.Vetor1;
import controller.Vetor2;
import controller.Vetor3;

public class Principal {
	
	public static void main(String[] args) {
		
        // INSTANCIA
        Vetor1 ex1 = new Vetor1();
        Vetor2 ex2 = new Vetor2();
        Vetor3 ex3 = new Vetor3();

        // EXECUTA
        ex1.resolver();
        ex2.resolver();
        ex3.resolver();
    }
}