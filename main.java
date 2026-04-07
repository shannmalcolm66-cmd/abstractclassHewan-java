import java.util.Scanner;

public class LuasPersegiPanjang {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String nama = "Shannon Malcolm Scott";
        String nim = "2515101101";

        double panjang;
        double lebar;
        double luas;

        System.out.print("Masukkan Panjang: ");
        panjang = input.nextDouble();

        System.out.print("Masukkan Lebar: ");
        lebar = input.nextDouble();

        luas = panjang * lebar;

        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Nama : " + nama);
        System.out.println("NIM  : " + nim);
        System.out.println("Luas Persegi Panjang = " + luas);

        input.close();
    }
}