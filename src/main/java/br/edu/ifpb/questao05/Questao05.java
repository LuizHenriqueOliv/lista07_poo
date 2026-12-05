package br.edu.ifpb.questao05;

public class Questao05 {
    public static void main(String[] args) {
        int[] idadesParaTestar = {25, -3, 200, 150, 0};

        for (int idade : idadesParaTestar) {
            try {
                Pessoa pessoa = new Pessoa(idade);
                System.out.println("Pessoa criada com idade: " + pessoa.getIdade());
            } catch (IdadeInvalidaException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
}
