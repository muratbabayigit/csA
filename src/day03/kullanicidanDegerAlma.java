package day03;


import java.util.Scanner;

public class kullanicidanDegerAlma {
    static void main() {

  /*
        kodlama sistemlerinde kodlar clean code (temiz kod) mantığınca az değişken kullanarak
        dinamik bir yapıda kurulması esas alınır. Yani kullanıcların saklanacak verileri
        değişkenler içine koyulması için kullanıcıdan alınır.
        Kullanıcıdan değer almak için Java içinde tanımlı olan Scanner class'ından
        yararlanılır.

        Clean Code Mantığı:Kısaca kod yazarken mümkün olduğunca az değişken kullanarak,
        mümkün olduğunca az ve öz kod yazmaktır.
   */

        Scanner emir=new Scanner(System.in);
        System.out.print("Adınız: ");
       // String ad=emir.next();// scan.next ilk boşluğa kadar olanı saklan
        String dogruAd=emir.nextLine();
        System.out.print("Yaşınızı Giriniz: ");
        int yas=emir.nextInt();


        //bu şekilde alınan ver tüm satırdaki veriyi saklar
        System.out.println("-----Sonuç------");
       // System.out.println(ad);
        System.out.println(dogruAd);
        System.out.println(yas);







    }
}
