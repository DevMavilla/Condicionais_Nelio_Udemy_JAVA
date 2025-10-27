import java.util.Locale;
import java.util.Scanner;

public class EX7 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        /*

        1- Leia 2 valores com uma casa decimal (x e y), que devem representar as coordenadas de um ponto em um plano.

        2- A seguir, determine qual o quadrante ao qual pertence o ponto, ou se está sobre um dos eixos cartesianos ou na origem (x = y = 0).

        3- Se o ponto estiver na origem, escreva a mensagem “Origem”.

        4- Se o ponto estiver sobre um dos eixos escreva “Eixo X” ou “Eixo Y”, conforme for a situação.

         */

        System.out.println("Digite um número com ponto EX: 0.0");
        double userEntranceX = sc.nextDouble();

        System.out.println("Digite outro número com ponto EX: 0.0");
        double userEntranceY = sc.nextDouble();


        if (userEntranceX == 0.0 && userEntranceY == 0.0) {
            System.out.println("Origem");
        }
        else if (userEntranceX < 0.0 && userEntranceY > 0.0) {
            System.out.println("Q2");
        }
        else if (userEntranceX < 0.0 && userEntranceY < 0.0) {
            System.out.println("Q3");
        }
        else if (userEntranceX > 0.0 && userEntranceY < 0.0) {
            System.out.println("Q4");
        }
        else{
            System.out.println("Q1");
        }

    }
}
