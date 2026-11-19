package day03;

import java.util.Scanner;

public class kullanicidanVeriAlma2 {
    static void main() {
  /*
    Kullanıcıdan ad, Soyad, Yaş, Okul, Kilo bilgilerini alarak
    aşaşğıdaki formatta yazdırınız

        Sayın Murat BABAYİĞİT hoşgeldiniz.
        Adı: Murat
        Soyadı: Babayiğit
        Okulu: MEST Okulları
        Yaşı:  46
        Kilosu: 78.5
        --- Bilgileirniz Sisteme Kayıt Edildi ---
   */

        Scanner sc = new Scanner(System.in);

        System.out.println("\nSayın ziyaretçi lütfen sizden istenen bilgileri sırası ile giriniz");
        System.out.print("Adınız: ");
        String isim = sc.nextLine();
        System.out.print("Soyadınız: ");
        String soyisim = sc.nextLine();
        System.out.print("Okulunuz: ");
        String okul = sc.nextLine();
        System.out.print("Yaşınız: ");
        int yas = sc.nextInt();
        System.out.print("Kilonuz: ");
        double kilo = sc.nextDouble();

        System.out.println("Sayın " + isim + " " + soyisim + " hoşgeldiniz.");
        System.out.println("\tAdı: " + isim);
        System.out.println("\tSoyadı: " + soyisim);
        System.out.println("\tOkulu: " + okul);
        System.out.println("\tYaşı: "+yas);
        System.out.println("\tKilosu: "+kilo);
        System.out.println("--- Bilgileirniz Sisteme Kayıt Edildi ---");


    }
}
