package iniciante.condicionais;

import java.util.Scanner;

public class LacosDeRepeticao {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);


        // Pergunta quantas pessoas podem ser cadastradas
        System.out.print("Quantas pessoas deseja cadastrar? ");

        int quantidadeMaximaDePessoas = teclado.nextInt();
        teclado.nextLine();


        // Array onde os nomes das pessoas serão guardados
        String[] nomesCadastrados = new String[quantidadeMaximaDePessoas];


        /*
         * Essa variável guarda a posição onde o próximo nome será colocado.
         *
         * Exemplo:
         *
         * nomesCadastrados
         *
         * posição:
         *
         * 0       1       2
         * [ ]     [ ]     [ ]
         *
         * próximaPosicaoParaGuardarNome = 0
         *
         * O primeiro nome vai para a posição 0.
         */
        int proximaPosicaoParaGuardarNome = 0;


        // Enquanto for false, o programa continua funcionando
        boolean continuarExecutandoPrograma = true;



        while (continuarExecutandoPrograma) {


            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar pessoa");
            System.out.println("2 - Listar pessoas");
            System.out.println("3 - Sair");
            System.out.print("Escolha: ");


            int opcaoEscolhidaNoMenu = teclado.nextInt();
            teclado.nextLine();



            switch (opcaoEscolhidaNoMenu) {


                case 1:


                    System.out.println("Cadastre o usuario");


                    /*
                     * Aqui estamos perguntando:
                     *
                     * "A posição onde vou salvar o próximo nome
                     * ainda existe dentro do array?"
                     *
                     * Exemplo:
                     *
                     * Array com 3 espaços:
                     *
                     * posição 0
                     * posição 1
                     * posição 2
                     *
                     *
                     * Se:
                     *
                     * próximaPosicaoParaGuardarNome = 0
                     *
                     * Faz:
                     *
                     * 0 < 3
                     *
                     * Verdadeiro.
                     *
                     * Então pode cadastrar.
                     */
                    if (proximaPosicaoParaGuardarNome < nomesCadastrados.length) {



                        /*
                         * Essa é a parte mais importante.
                         *
                         * Vamos imaginar:
                         *
                         * próximaPosicaoParaGuardarNome = 0
                         *
                         * Então o Java entende:
                         *
                         * nomesCadastrados[0] = nome digitado
                         *
                         *
                         * Se o usuário digitar:
                         *
                         * João
                         *
                         * fica:
                         *
                         * nomesCadastrados[0] = "João"
                         */

                        nomesCadastrados[proximaPosicaoParaGuardarNome] = teclado.nextLine();



                        /*
                         * Depois que salvou o nome,
                         * precisamos mudar a posição.
                         *
                         * Antes:
                         *
                         * próximaPosicaoParaGuardarNome = 0
                         *
                         * Depois:
                         *
                         * próximaPosicaoParaGuardarNome = 1
                         *
                         *
                         * Assim o próximo nome não vai apagar o anterior.
                         */
                        proximaPosicaoParaGuardarNome++;



                    } else {


                        System.out.println("Array cheio!");


                    }


                    break;



                case 2:


                    System.out.println("Pessoas cadastradas:");


                    for (int posicaoDoNome = 0;
                         posicaoDoNome < proximaPosicaoParaGuardarNome;
                         posicaoDoNome++) {


                        System.out.println(nomesCadastrados[posicaoDoNome]);


                    }


                    break;



                case 3:


                    System.out.println("Saindo do sistema");

                    continuarExecutandoPrograma = false;


                    break;



                default:


                    System.out.println("Opção inválida");


            }


        }


        teclado.close();

    }

}