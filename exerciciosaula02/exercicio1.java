import java.util.Scanner;
public class exercicio1 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.print("Livro: ");
        String livro = entrada.nextLine();
        System.out.print(" Dias em atraso: ");
        int diasAtraso = entrada.nextInt();

        double multaTotal = diasAtraso * 1.25;

        String linha = "=".repeat(40);
        System.out.println(linha);
        System.out.printf("%10sAVISO DE MULTA - BIBLIOTECA/n", "");
        System.out.println(linha);
        System.out.printf("%-16s", "Livro:");
        System.out.printf("Dias em atraso: ");
        System.out.printf("%d\n", 10);






    }
}