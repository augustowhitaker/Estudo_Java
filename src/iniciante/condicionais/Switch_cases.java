package iniciante.condicionais;

import java.util.Scanner;

public class Switch_cases {
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        System.out.println("escolha um personagem um personagem personagem");
        System.out.println("1 - Naruto Uzumaki");
        System.out.println("2 - Sasuke Uchida");
        System.out.println("3 - Sakura Haruno");
        
        int escolhaDoUsuario = scan.nextInt();
        switch (escolhaDoUsuario) {
            case 1: 
                System.out.println("Eu sou o Naruto Uzumaki");                
                break;
            case 2: 
                System.out.println("Eu sou Sasuke Uchida");                
                break;
            case 3: 
                System.out.println("Eu sou a Sakura Haruno");                
                break;
                
                default:
                    System.out.println("Escolha alguem valido");
                    break;
                }

                scan.close();
            }
}
