package iniciante.condicionais;

import java.util.Scanner;

public class SistemaNinjas {
    public static void main(String[] args) {

        // O Scanner é como a "orelha" do programa: ele escuta o que a pessoa digita no teclado.
        Scanner scan = new Scanner(System.in);

        // ===== 1) VALIDAÇÃO COM WHILE + IF =====
        // "while" significa "enquanto a condição for verdadeira, repita".
        // Aqui repetimos a pergunta até a pessoa digitar um número maior que zero.
        int quantidade = 0;
        while (quantidade <= 0) {
            System.out.print("Quantos ninjas deseja cadastrar? ");
            quantidade = scan.nextInt(); // nextInt lê apenas números inteiros

            // "if" é "se"; o "else" seria "senão". Aqui avisamos quando o número é inválido.
            if (quantidade <= 0) {
                System.out.println("Número inválido! Digite pelo menos 1 ninja.");
            }
        }

        // Depois do nextInt() sobra um Enter (quebra de linha) na fila do teclado.
        // Este nextLine() descarta esse Enter para o primeiro nome não virar vazio.
        scan.nextLine();

        // ===== 2) ARRAYS: listas com tamanho fixo =====
        // "new String[quantidade]" cria 'quantidade' espaços para guardar textos (nomes).
        // "new int[quantidade]" cria a mesma quantidade de espaços para números (idades).
        // São arrays paralelos: a posição 0 do nome combina com a posição 0 da idade.
        String[] nomes = new String[quantidade];
        int[] idades = new int[quantidade];

        // ===== 3) CADA VOLTA DO FOR PREENCHE UMA FICHA =====
        // Imagine duas gavetas com o mesmo número:
        //   gaveta 0 -> nome do ninja 0 e idade do ninja 0
        //   gaveta 1 -> nome do ninja 1 e idade do ninja 1
        // O for dá uma volta para cada gaveta. A variável i é o número da gaveta:
        // começa em 0 e, no fim de cada volta, o i++ avança para a próxima.
        // "i < nomes.length" quer dizer: pare quando não houver mais gavetas.
        // Exemplo com 2 ninjas: volta 1 (i = 0) cadastra Naruto; volta 2 (i = 1) cadastra Sasuke.
        for (int i = 0; i < nomes.length; i++) {

            // Como o computador conta a partir do 0, mostramos i + 1 para a pessoa ler "Nome 1".
            System.out.print("Nome " + (i + 1) + ": ");
            nomes[i] = scan.nextLine(); // coloca o nome digitado dentro da gaveta i

            // Agora a idade. Regra simples: idade não pode ser negativa.
            // Começamos com -1 só para obrigar a pergunta a acontecer a primeira vez.
            // Pense no -1 como um "ainda não respondi".
            int idade = -1;

            // Enquanto a resposta estiver errada (menor que 0), perguntamos de novo.
            // Se a pessoa digitar 17, a condição vira falsa e o while termina.
            while (idade < 0) {
                System.out.print("Idade do ninja " + (i + 1) + ": ");
                idade = scan.nextInt();

                // Avisa só quando o número for negativo. Se estiver certo, não diz nada.
                if (idade < 0) {
                    System.out.println("Idade inválida! Tente novamente.");
                }
            }

            // O nextInt() leu apenas o número e deixou o Enter na fila do teclado.
            // Sem esta linha, o nome da próxima volta começaria vazio.
            scan.nextLine();

            // Guarda a idade na gaveta i do outro array, ao lado do nome da gaveta i.
            idades[i] = idade;
        }

        // ===== 4) MENU COM DO...WHILE + SWITCH =====
        // do...while executa o bloco pelo menos uma vez e repete enquanto "opcao != 0".
        int opcao;
        do {
            System.out.println("\n===== MENU DO DOJÔ =====");
            System.out.println("1 - Listar ninjas");
            System.out.println("2 - Buscar ninja pelo nome");
            System.out.println("3 - Ver média de idade");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scan.nextInt();
            scan.nextLine(); // mais uma vez, descarta o Enter

            // switch analisa o valor de "opcao" e escolhe um dos "case".
            // O break impede que o programa caia no próximo case.
            switch (opcao) {
                case 1:
                    // Percorremos o array com for para mostrar cada posição.
                    for (int i = 0; i < nomes.length; i++) {
                        // Operador ternário é um if/else curto:
                        // condição ? valor se verdadeiro : valor se falso
                        String situacao = idades[i] >= 18 ? "maior de idade" : "menor de idade";
                        System.out.println((i + 1) + " - " + nomes[i] + " (" + idades[i]
                                + " anos, " + situacao + ")");
                    }
                    break;

                case 2:
                    System.out.print("Digite o nome para buscar: ");
                    String procurado = scan.nextLine();

                    // boolean guarda verdadeiro (true) ou falso (false).
                    boolean encontrado = false;
                    for (int i = 0; i < nomes.length; i++) {
                        // equalsIgnoreCase compara ignorando letras maiúsculas/minúsculas.
                        if (nomes[i].equalsIgnoreCase(procurado)) {
                            System.out.println("Encontrei " + nomes[i] + " na posição " + i + " do array.");
                            encontrado = true;
                            break; // sai do for: já encontrou, não precisa continuar
                        }
                    }
                    if (!encontrado) { // "!" quer dizer "não"
                        System.out.println("Ninja não encontrado.");
                    }
                    break;

                case 3:
                    // Somamos todas as idades dentro do for e dividimos pelo total depois.
                    int soma = 0;
                    for (int i = 0; i < idades.length; i++) {
                        soma += idades[i]; // atalho para: soma = soma + idades[i]
                    }
                    int media = soma / idades.length;
                    System.out.println("Média de idade: " + media + " anos");
                    break;

                case 0:
                    System.out.println("Encerrando o sistema... até logo!");
                    break;

                default:
                    // default é o "senão" do switch: pega qualquer opção não listada.
                    System.out.println("Opção inválida. Escolha de 0 a 3.");
            }
        } while (opcao != 0);

        scan.close(); // fecha o Scanner e libera o teclado
    }
}
