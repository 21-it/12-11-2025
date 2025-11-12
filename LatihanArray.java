import java.util.Scanner;

public class LatihanArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah baris: ");
        int baris = input.nextInt();
        
        System.out.print("\nMasukkan jumlah kolom: ");
        int kolom = input.nextInt();

        int[][] array = new int[baris][kolom];

        System.out.println("\nMasukkan elemen array: ");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Elemen [" + i + "][" + j + "]: ");
                array[i][j] = input.nextInt();
            }
        }

        System.out.println("\nHasil tampilan array: ");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
        input.close();
    }
}