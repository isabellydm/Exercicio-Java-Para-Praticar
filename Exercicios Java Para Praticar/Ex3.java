import java.util.Scanner;

class Ex3 {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        //Construa um algoritmo que peça ao usuário dois números e exiba todos os número entre eles. 
        //Se o primeiro for menor que o segundo, exiba em ordem crescente. 
        //Senão, exiba em ordem decrescente. 

        int num1;
        int num2;

        System.out.println("Informe dois números: ");
        System.out.println("1° número: ");
        num1 = s.nextInt();
        System.out.println("2° número: ");
        num2 = s.nextInt();

        if (num1 < num2) {
            // contagem começa no numero 1, conta até os numeros abaixo do num2 e cada vez + 1 número.
            for (int cont = num1 + 1; cont < num2; cont++) {
                System.out.println("Contagem " + cont);
            }
        } else if (num1 > num2) {
            // contagem começa no número 1, conta de modo decrescente até antes do número e cada vez - 1 número.
            for (int cont = num1 - 1; cont > num2; cont--) {
                System.out.println("Contagem: " + cont);
            }
        } else {
            // se os números são iguais não há números inteiros entre eles para fazer a contagem.
            System.out.println("Os números são iguais!");
        }

    }
}
