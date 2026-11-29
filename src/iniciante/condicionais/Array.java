package iniciante.condicionais;

import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);

        System.out.println("Quantos ninja quer cadastrar ?");
        int cadastro = scan.nextInt();
        scan.nextLine();

       
        String[] nomes = new String[cadastro];

        for(int i = 0; i < nomes.length; i++){
            System.out.print("Nome " + (i + 1) + " : ");
            nomes[i] = scan.nextLine();
        }
        System.out.println("\nLista de nomes");
        for(int i = 0; i < nomes.length; i++){
            System.out.println("=================");
            System.out.println(nomes[i]);
        }
        System.out.println("=================");
        
        scan.close();
    }
}
