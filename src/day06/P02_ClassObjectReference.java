package day06;

import java.awt.*;
import java.util.Scanner;

public class P02_ClassObjectReference {


    static void main() {
        // Class (Sınıf): bir veri türünün yapabildiği işlemleri tanımlar

        // Scanner: Veri alma işlevi yapar   Math : Matematiksel İşlemler yapar

        // Object (Nesne) : Class içinde objeye atanan değeri ifade eder

        // Reference: Değişkeni saklayan eleman

        Scanner scan=new Scanner(System.in);

        String isim="Murat";

        //Constructor nesenenin başlangıç durumunu hazırlar


        String isim36737=new String("Murat");
        System.out.println(isim36737);
        Point p01=new Point();  // parametresiz constructor
        System.out.println(p01);
        Point p02=new Point(3,4); //parametreli constructor

        System.out.println(p02);




    }




}
