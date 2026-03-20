import java.util.Scanner;
import java.time.*;

public class aaaa {
    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        while (true){
        int n = lerInt();
        int[] vetor = vetorAleatorio(n);
        //imprimirVetor(vetor);

        long start = System.nanoTime();
          int posMaior =  acharPosMaior(vetor);
        long finish = System.nanoTime();

        

        System.out.printf("Posição maior: %d \n Tempo para achar: %d\n", posMaior, (finish - start));
        }
    }

    // Encontra a posição do maior
    public static int acharPosMaior(int[] vetor){
        
        int maior = 0;
        int posMaior = 0;
        for (int i = 0; i < vetor.length; i++) {
            if(vetor[i] > maior){
                maior = vetor[i];
                posMaior = i;
            }
        }
             return posMaior;  
    }

    // Imprimir vetor
    public static void imprimirVetor(int[] v) {

        for (int i = 0; i < v.length; i++) {
            System.out.printf(" %d ", v[i]);

        }
        System.out.println();
    }

    // Prenche vetor aleatório
    public static int[] vetorAleatorio(int n) {
        int[] vetor = new int[n];
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = (int) (Math.random() * 10);
        }

        return vetor;

    }

    // Ler inteiro
    public static int lerInt() {

        int valor = LER.nextInt();
        return valor;
    }
}
