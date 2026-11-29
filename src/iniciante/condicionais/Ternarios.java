package iniciante.condicionais;

import java.util.Scanner;

public class Ternarios {
    public static void main(String[] args) {
         
        Scanner teclado = new Scanner(System.in);
        System.out.println("Quantas missoes realizadas ?");
        int numeroDeMissoes = teclado.nextInt();
        
        
        System.out.println((numeroDeMissoes >= 14 ? "Apto para passar de nivel " : "Precisa de mais missoes"));


        teclado.close();
    }
}
