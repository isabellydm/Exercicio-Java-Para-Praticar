import java.util.Scanner;

class Ex1 {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        //Construa um programa que exiba os valores entre dois números informados pelo usuário.

        int num1;
        int num2;

        System.out.println("Informe dois números: ");

        System.out.println("Número 1: ");
        num1 = s.nextInt();

        System.out.println("Número 2: ");
        num2 = s.nextInt();

        if (num1 < num2) {
            //Contador (onde começa a contagem) - até onde o loop vai - o que ocorre a cada repetição
            for (int cont = num1 + 1; cont < num2; cont ++) {
                System.out.println("Contagem " + cont);
            }
        } else if (num1 > num2) {
            for (int cont = num1 - 1; cont > num2; cont --) {
                System.out.println("Contagem " + cont);
            }
        } else {
            System.out.println("Os números são iguais!");
        }

    }
}
