import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n=== Exercicios com Vetores ===");
            System.out.println("1 - Ordenar vetor e contar vogais");
            System.out.println("2 - Alterar vetor par/impar");
            System.out.println("3 - Inverter nome");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    exercicio1();
                    break;
                case 2:
                    exercicio2();
                    break;
                case 3:
                    exercicio3();
                    break;
                case 0:
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
                    break;
            }
        } while (opcao != 0);

        SCANNER.close();
    }

    private static void exercicio1() {
        System.out.print("\nInforme a quantidade de numeros do vetor: ");
        int n = lerTamanhoVetor();
        int[] numeros = new int[n];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Informe o numero da posicao " + i + ": ");
            numeros[i] = lerInteiro();
        }

        bubbleSort(numeros);

        System.out.println("Vetor ordenado: " + Arrays.toString(numeros));

        System.out.print("Informe um nome: ");
        String nome = SCANNER.nextLine();

        int quantidadeVogais = contarVogais(nome);
        System.out.println("Quantidade de vogais no nome: " + quantidadeVogais);
    }

    private static void exercicio2() {
        System.out.print("\nInforme a quantidade de numeros do vetor: ");
        int n = lerTamanhoVetor();
        int[] numeros = new int[n];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Informe o numero da posicao " + i + ": ");
            numeros[i] = lerInteiro();
        }

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                numeros[i] = numeros[i] * 2;
            } else {
                numeros[i] = (int) Math.pow(numeros[i], 2);
            }
        }

        System.out.println("Novo vetor: " + Arrays.toString(numeros));
    }

    private static void exercicio3() {
        System.out.print("\nInforme um nome: ");
        String nome = SCANNER.nextLine();
        char[] letras = nome.toCharArray();

        for (int inicio = 0, fim = letras.length - 1; inicio < fim; inicio++, fim--) {
            char temporario = letras[inicio];
            letras[inicio] = letras[fim];
            letras[fim] = temporario;
        }

        System.out.println("Nome invertido: " + new String(letras));
    }

    private static void bubbleSort(int[] numeros) {
        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temporario = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temporario;
                }
            }
        }
    }

    private static int contarVogais(String texto) {
        char[] caracteres = texto.toLowerCase().toCharArray();
        int quantidade = 0;

        for (char caractere : caracteres) {
            if (caractere == 'a'
                    || caractere == 'e'
                    || caractere == 'i'
                    || caractere == 'o'
                    || caractere == 'u') {
                quantidade++;
            }
        }

        return quantidade;
    }

    private static int lerTamanhoVetor() {
        int tamanho;

        do {
            tamanho = lerInteiro();
            if (tamanho <= 0) {
                System.out.print("Informe um tamanho maior que zero: ");
            }
        } while (tamanho <= 0);

        return tamanho;
    }

    private static int lerInteiro() {
        while (!SCANNER.hasNextInt()) {
            System.out.print("Valor invalido. Informe um numero inteiro: ");
            SCANNER.next();
        }

        int valor = SCANNER.nextInt();
        SCANNER.nextLine();
        return valor;
    }
}
