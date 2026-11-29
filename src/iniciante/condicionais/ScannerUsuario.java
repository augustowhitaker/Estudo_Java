package iniciante.condicionais;

import java.util.Scanner;

public class ScannerUsuario {
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite um nome");
        String nome = scan.nextLine();

        System.out.println("O nome digitado em scan " + nome);

     
        scan.close();
    }
}