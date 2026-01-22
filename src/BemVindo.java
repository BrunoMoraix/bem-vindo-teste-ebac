import java.util.Scanner;

public class BemVindo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, digite seu nome:");
        String nome = scanner.nextLine();

        System.out.println("Digite seu cpf:");
        String cpf = scanner.nextLine();

        System.out.println("Digite sua idade:");
        int idade = scanner.nextInt();

        System.out.println("Digite seu peso:");
        double peso = scanner.nextDouble();

        System.out.println("Digite sua altura:");
        double altura = scanner.nextDouble();

        System.out.println("Digite seu estado civil:");
        String estado = scanner.nextLine();

        System.out.println("Seu nome é "+ nome +", seu cpf é "+cpf+", sua idade é "+idade+ ", seu peso é "+peso+"kg, sua altura é "+altura+" e seu estado civil é"+estado);


    }
}
