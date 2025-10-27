import java.util.Locale;
import java.util.Scanner;


public class EX5 {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);




        double[] prices = {4.00, 4.50, 5.00, 2.00, 1.50};
        String[] product = {"Cachorro quente", "X-Salada", "X-Bacon", "Torrada Simples", "Refrigerante"};
        double cart;


        System.out.println("" +
                "Escolha uma opção: \n" +
                "0 - Cachorro quente \n" +
                "1 - X-Salada \n" +
                "2 - X-Bacon \n" +
                "3 - Torrada Simples \n" +
                "4 - Refrigerante");


        byte code;
        code = sc.nextByte();



        if (code < 0 || code > 4){
            System.out.println("Opção inválida");
        }else{
            System.out.println("Você escolheu: " + product[code]);


            System.out.println("Qual será a quantidade?");
            int quantit = sc.nextInt();


            double total = quantit * prices[code];


            System.out.printf("Total a pagar: R$ %.2f%n", total);



        }
    }

}
