import java.util.Scanner;

public class EX3 {
    public static void main (String[] args){

        Scanner sc = new Scanner (System.in);

        System.out.println("Digite um número");
        int x = sc.nextInt();

        System.out.println("Digite outro número");
        int y = sc.nextInt();



        if (x % y == 0 || y % x == 0) {
            System.out.println(x + " é multiplo de " + y);
        }
        else{
            System.out.println(" Nem X nem y são multíplos um de outro");
        }
        sc.close();
    }
}

