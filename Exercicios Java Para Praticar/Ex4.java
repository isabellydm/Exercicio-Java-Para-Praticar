import java.util.Scanner;

class Ex4 {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        //Construa um algoritmo que calcule a soma de números pares que o usuário informar enquanto ele não digitar zero.
        //O usuário pode informar qualquer número entre 0 e 100.
        //Mas só deve ser somado se ele for par. Encerrar o laço quando o usuário digitar 0.

        int numero;
        int soma = 0;

        System.out.println("Informe um número (digite 0 para sair): ");
        numero = s.nextInt();

        while (numero != 0) {
            System.out.println("Informe um número (digite 0 para sair): ");
            numero = s.nextInt();

            if (numero > 0 && numero <= 100) {
                if (numero % 2 == 0) {
                    soma += numero;
                    System.out.println("Número somado! ");
                } else {
                    System.out.println("Número não somado!");
                }
            } else if (numero != 0) {
                System.out.println("Número fora do padrão esperado (0 - 100).");
            }
            System.out.println("Resultado da soma dos valores pares é = " + soma);
        }
    }
}