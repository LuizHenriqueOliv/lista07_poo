package br.edu.ifpb.questao06;

public class Questao6 {

    // Exceção própria que será lançada no lugar da original
    static class ProcessamentoException extends Exception {
        public ProcessamentoException(String mensagem, Throwable causa) {
            super(mensagem, causa); // mantém a exceção original como causa
        }
    }

    // Captura a exceção original e relança uma nova, preservando a causa
    static int converterParaInteiro(String texto) throws ProcessamentoException {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new ProcessamentoException("Falha ao processar o valor: " + texto, e);
        }
    }

    public static void main(String[] args) {
        try {
            converterParaInteiro("abc");
        } catch (ProcessamentoException e) {
            System.out.println("Exceção relançada: " + e.getMessage());

            // Acessando a causa (exceção original)
            Throwable causa = e.getCause();
            System.out.println("Tipo da causa: " + causa.getClass().getName());
            System.out.println("Mensagem da causa: " + causa.getMessage());

            // Mostra a pilha completa, incluindo "Caused by: ..."
            System.out.println("\n--- Stack trace completo ---");
            e.printStackTrace();
        }
    }
}
