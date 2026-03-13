import java.util.Scanner;

public class IdadePessoas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int idade;
        int contAdultos = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite a idade da pessoa " + i + ": ");
            idade = sc.nextInt();

            if (idade >= 18) {
                contAdultos++;
            }
        }

        System.out.println("Quantidade de pessoas com 18 anos ou mais: " + contAdultos);

        sc.close();
    }
}