package day04;

import java.util.Scanner;

public class P03_Ornek {

    static void main() {
        //Öğrenci Kayıt Programı
        int ogrNo=2610001;
        Scanner scan=new Scanner(System.in);
        // 1. Kayıt
        System.out.print("Adınız: ");
        String isim=scan.nextLine();
        System.out.print("Soyadınız: ");
        String soyisim=scan.nextLine();

        System.out.println("----- Kayıt Bilgileriniz -----");
        System.out.println("\tAdı: "+isim);
        System.out.println("\tSoyadı: "+soyisim);
        int ogrNo1=ogrNo;
        System.out.println("\tÖğrenci No: "+ogrNo1);
        ogrNo++; //ogrNo+=1 aynı işi yapar
        //2. Kayıt
        System.out.print("Adınız: ");
        String isim2=scan.nextLine();
        System.out.print("Soyadınız: ");
        String soyisim2 =scan.nextLine();

        System.out.println("----- Kayıt Bilgileriniz -----");
        System.out.println("\tAdı: "+isim2);
        System.out.println("\tSoyadı: "+ soyisim2);
        int ogrNo2=ogrNo;
        System.out.println("\tÖğrenci No: "+ogrNo2);


    }
}
