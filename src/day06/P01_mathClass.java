package day06;

public class P01_mathClass {
    static void main() {
  /*
        Math Class'ı içerisinde sqrt(), pow(), abs() vb metotlar içeren
        ve bazı matematiksel işlemleri kısa yoldan yapmamıza yarayan
        bir sınıf'tır(class'tır)

   */

        double result = Math.sqrt(16.0);
        System.out.println(result); // 4.0

        // Math: metdoun ait olduğu sınıf(class)
        // sqrt(): karekök alma işlemlerinin içinde olduğu metot
        // parantez içine yazdığımız ise argüman(parametre) olarak ifade edilir.
        // Metodun işlem sırasında kullancağı değeri ifade eder

        // abs() metodu içine konulan parametrenin mutlak değerini alır. Hem int hem double dönebilir
        int a = -2;
        int result2 = Math.abs(a);   //  |-2|= 2
        System.out.println(result2);


        //pow bir sayının üssünü(kuvvetini) alma işlemi yapar ve sonuç double döner
        double b = 2;
        double c = 256;
        // b ve c değerlerinin 36 kuvvetini bulsun
        double result3=Math.pow(b,36);
        System.out.println(result3);
        double result4=Math.pow(c,36);
        System.out.println(result4);

        // random() metodu: Bu metod verilen aralıkta rastgele sayı üretilmesini sağlar

        double d=Math.random();
 /*
        random metodu içine parametre girilmezse 0.0-1.0 arasında rastgele bir sayı üretir.
        random metodu double bir sayı üretir.

  */
        System.out.println(d); // (1) 0.5097126797934468     (2) 0.5236818451623554
        System.out.println("--------------------------------------------------");
        //1-6 arasında rastgele bir sayı üretsin ve tam sayı olsun

        int zarDegeri1= (int)(Math.random()*6)+1;
        //System.out.println(zarDegeri1);
        int zarDegeri2= (int)(Math.random()*6)+1;
        //System.out.println(zarDegeri2);

        System.out.println("Zar Değerleri: "+zarDegeri1+","+zarDegeri2);



        // 10 ile 95 arasında rastgele bir sayı üret
        int aralik=95-10;
        int min=10;
        int sayi=(int) (Math.random()*aralik)+min;
        System.out.println(sayi);

/*
        Sınavlarda özellikle çoktan seçmeli sorularda tuzak cevaplar olabilir

        (int)(Math.random()*6) ----->Doğru
        ((int)(Math.random())*6 ----> Yanlış
        (int) Math.random()*6  -----> Yanlış
 */

        //24 öğrenciye rasgele numara atansın

        int number=(int)(Math.random()*24)+1;

        System.out.println("Öğrenci No: "+number);



    }
}
