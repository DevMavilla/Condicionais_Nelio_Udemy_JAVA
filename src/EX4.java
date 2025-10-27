import java.util.Scanner;

public class EX4 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int inicio, fim;

        System.out.println("Digite o horário de incicio do jogo");
         inicio = sc.nextInt();

        System.out.println("Digite o horário final do jogo");
         fim = sc.nextInt();

         int duracao;

         if(inicio < fim){
             duracao =fim - inicio;
         }
         else {
             duracao = 24 - inicio + fim;
         }
        System.out.println(" O jogo durou " + duracao + "hora(s)");

        sc.close();
    }
}
