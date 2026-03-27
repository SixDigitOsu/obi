    import java.util.Scanner;

    public class media {
        final static Scanner LER = new Scanner(System.in);

        public static void main(String[] args) {
            int[] vetor = vetor();
            int c = medimedimedi(vetor);
            System.out.println(c);

        }

        // média mediana
        public static int medimedimedi(int[] vetor) {
            int mediana = vetor[0];

            int c = (((mediana * 3) - vetor[1]) - mediana);
            return c;
        }

        // Ler e ordena
        public static int[] vetor() {
            int[] vetor = new int[2];
            vetor[0] = lerInt();
            vetor[1] = lerInt();

            int varTroca = 0;
            if (vetor[0] > vetor[1]) {
                varTroca = vetor[1];
                vetor[1] = vetor[0];
                vetor[0] = varTroca;
            } 
            return vetor;
        }

        // Ler inteiro
        public static int lerInt() {

            int valor = LER.nextInt();
            return valor;
        }
    }
