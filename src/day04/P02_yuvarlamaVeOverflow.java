package day04;

public class P02_yuvarlamaVeOverflow {
    static void main() {

        int a = 2132165515;
        // her data türünün alabileceği maksimum ve minimum değerler vardır
        // bu değerlerin altında ve üstünde değerler girilirse hata verir

        //integer'ın alacağı maksimum ve minimum değerler nedir?
        // nasıl akılda kalır?

        System.out.println("Integer Maksimum Degeri: " + Integer.MAX_VALUE);
        // Integer Maksimum Degeri: 2147483647
        System.out.println("Integer Minimum Değeri: " + Integer.MIN_VALUE);
        // Integer Minimum Değeri: -2147483648
        System.out.println("--------------------------------");
        int soruDegeri = Integer.MAX_VALUE + 1;
        System.out.println(soruDegeri); // -2147483648
        int soruDegeri2 = Integer.MIN_VALUE - 1;
        System.out.println(soruDegeri2);

        //maksimum değer bir eklersek ya da minimum değerden 1 çıkarırsak
        // sınırları aşma durumu olur. Bu durumda
        //minimumdan bir çıkarırsak maks değeri verir(en sona gider)
        //maksimuma 1 eklersek minimumu verir (en başa gider)

        //Yuvarlama casting sırasında ortaya çıkan
        // double bir değeri int yaparken virgülden sonrasının atılmasıdır
        //yani aşşağı ya da yukarı yuvarlama durmu yoktur
        // 3.9 olan bir double değeri int yapılırsa 3 olur

    }
}
