package day05;

import java.util.Scanner;

public class P03_ogrenciKayit {

    public static void ogrenciKayit(){
        Scanner scan=new Scanner(System.in);
        System.out.print("Adınız: ");
        String isim=scan.nextLine();
        System.out.print("Soyadınız: ");
        String soyad= scan.nextLine();
        System.out.print("Yaşınız: ");
        int yas= scan.nextInt();
        System.out.print("Telefon Numaranız: ");
        int telefonNumarasi=scan.nextInt();
        System.out.println("Bilgileriniz\n\tAdınız Soyadınız:");
    }

    static void main() {
        ogrenciKayit();

    }

    // Method oluştururken isimYaz() şeklinde yazılır
    // parantez içine ise parametre ve argüman girilir
    // sayilariTopla(int a, int b)
    // buradaki int a ve int b parametreyi ifade eder.
    // Yani kullanılacak olan parametre değerlerinin türünü söyler
    // Metodu kullanırken ise sayilaritopla(12,15) şeklinde yazarken
    // verilen değerler(12,15) ise argüman olarak adlandırılır.
}
