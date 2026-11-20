package day04;

import java.util.Scanner;

public class P01_GecenDers {
    static void main() {

        //atama operatörü ile variable içine deger koyma
        int a = 127;  // dataTürü dataAdı = deger ;
        double b = 12.5;
        boolean basariliMi = true;

        String isim = "Murat";
        String ders = "Bu ders çok güzel";

        Scanner scan=new Scanner(System.in);
        System.out.print("Adınızı Giriniz: ");
        String isim2=scan.nextLine();
        System.out.println(isim2);


        int x=7;
        int y=2;
        System.out.println((double)x/y);

    }
}
