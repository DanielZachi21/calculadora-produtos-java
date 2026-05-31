import java.util.Scanner;

public class Main {

    public static double calcularPrecoPequeno(double precoBase) {
        return precoBase;
    }

    public static double calcularPrecoMedio(double precoBase) {
        return precoBase + 5.00;
    }

    public static double calcularPrecoGrande(double precoBase) {
        return (precoBase * 1.20) + 8.00;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double valorLanche = 20.00;

        System.out.println("--- CALCULADORA DE PRODUTOS ---");
        System.out.println("Preço base do produto: R$ " + valorLanche);
        System.out.println("Escolha o tamanho (P, M ou G): ");

        String escolha = teclado.next().toUpperCase();

        switch (escolha) {
            case "P":
                double finalPequeno = calcularPrecoPequeno(valorLanche);
                System.out.println("Valor tamanho P: R$ " + finalPequeno);
                break;

            case "M":
                double finalMedio = calcularPrecoMedio(valorLanche);
                System.out.println("Valor tamanho M: R$ " + finalMedio);
                break;

            case "G":
                double finalGrande = calcularPrecoGrande(valorLanche);
                System.out.println("Valor tamanho G: R$ " + finalGrande);
                break;

            default:
                System.out.println("Tamanho inválido! Escolha apenas P, M ou G.");
                break;
        }

        teclado.close();
    }
}