package br.edu.ifpb.questao04;

public class questao04 {

    public static void main(String[] args) {
        int[] numeros = new int[5];

        try (Scanner scanner = new Scanner(System.in)) {

            // Leitura dos 5 números
            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Digite o número " + (i + 1) + ": ");
                numeros[i] = scanner.nextInt();
            }

            // Acesso a um índice informado pelo usuário
            System.out.print("Digite o índice que deseja acessar: ");
            int indice = scanner.nextInt();

            System.out.println("Valor no índice " + indice + ": " + numeros[indice]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Índice inválido! O array possui índices de 0 a 4.");
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida! Digite apenas números inteiros.");
        }
    }
}
