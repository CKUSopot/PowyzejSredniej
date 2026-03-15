import java.util.Scanner;

/**
 * 7. Wzorując się na przykładzie 2 i 3 napisz program PowyzejSredniej, który zapyta
 * użytkownika ile operacji bankowych zostało wykonanych. Stworzy tablicę do
 * przechowywania wpisanej przez użytkownika liczby operacji, a następnie wczyta te
 * operacje. Program powinien wyliczyć średnią z wprowadzonych kwot oraz wypisać te
 * kwoty, które są większe od średniej.
 */
public class PowyzejSredniej {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj ile operacji bankowych zostało wykonanych: ");
        int ileOperacji = sc.nextInt();
        float[] operacji = new float[ileOperacji];
        float suma = 0;
        for (int i = 0; i < ileOperacji; i++) {
            System.out.printf("Podaj kwotę operacyj %d: ", i+1);
            operacji[i] = sc.nextFloat();
            suma += operacji[i];
        }
        float media = suma / ileOperacji;
        System.out.printf("Średnia jest: %.2f\n", media);
        System.out.print("Kwoty, które są większe od średniej wynosi: ");
        for(float element: operacji){
            if(element > media){
                System.out.printf("%.2f zł ", element);
            }
        }
    }
}
