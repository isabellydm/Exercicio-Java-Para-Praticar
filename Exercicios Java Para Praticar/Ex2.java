import java.util.Scanner;

class Ex2 {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        //Agora repita o exercício anterior e somente exiba a lista de números do exercício anterior se o segundo valor for maior que o primeiro.

        int num1;
        int num2;

        System.out.println("Informe dois números: ");

        System.out.println("Número 1: ");
        num1 = s.nextInt();

        System.out.println("Número 2: ");
        num2 = s.nextInt();

        if (num2 > num1) {
            for (int cont = num1 + 1; cont > num2; cont++) {
                System.out.println("Contagem " + cont);
            }
        } else {
            System.out.println("Não foi possível exibir a lista");
        }
    }
}
