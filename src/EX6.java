import java.util.Scanner;

public class EX6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int userNumber;




        while (true) {
            System.out.println("Comparador de escala númerica\n Digite um número entre 0 - 100: ");
            userNumber = sc.nextInt();


            if (userNumber < 0) {
                System.out.println("Saindo do programa\n");
                break;
            } else if (userNumber > 100) {
                System.out.println("Número inválido");
            } else if (userNumber <= 25) {
                System.out.println("O número selecionado está entre o intervalo 0 - 25\n");
            } else if (userNumber <= 50) {
                System.out.println("O número selecionado está entre o intervalo 26 - 50\n");
            } else if (userNumber <= 75) {
                System.out.println("O número selecionado está entre o intervalo 51 - 75\n");
            } else {
                System.out.println("O número selecionado está entre o intervalo 76 - 100\n");
            }


        }
    }
}
