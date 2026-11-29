package iniciante.condicionais;

public class If_Else {
    public static void main(String[] args) {
        
        int idade = 18;
        String nome = "Naruto Uzumaki";
        boolean hokage = false;
        short numeroDeMissoes = 14;
        

        if(idade >= 18 && nome.equalsIgnoreCase("Sakura") && numeroDeMissoes >= 14){
            hokage = true;
        if(hokage){
            System.out.println("Manda na porra toda");
            }
        }
        else{
            System.out.println("em evolucao");
        }
    }
}
