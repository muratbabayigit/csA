package day04;

public class P03_BilesikAtamaOperatoru {
    static void main() {
        // bir int x variable'ı içine bir değer atayalım
        // bir süre sonra x değerini 3 arttıralım
        // Bu yapmak için 2 yol vardır

        //1.yol
        int x = 3;
        System.out.println("X Değeri: "+ x);
        x=x+3; //x değerine 3 ekleyip yeniden x'e atadık
        System.out.println("X Yeni Değeri: "+ x);

        //2.Yol
        int y = 3;
        System.out.println("Y Değeri: "+ y);
        y+=3; // y değerine 3 ekleyip yeniden y'e atadık
        System.out.println("Yeni Y Değeri: "+ y);

/*
        a+=3    a değerine 3 ekleyip yeni değeri yeniden yeni a değeri olarak kaydet
        a-=3    a değerinden 3 çıkar yeni değeri yeniden yeni a değeri olarak kaydet
        a*=3    a değerini 3 ile çarp yeni değeri yeniden yeni a değeri olarak kaydet
        a/=3    a değerini 3 e böl yeni değeri yeniden  yeni a değeri olarak kaydet
        a++;     a değerini 1 artırır
        a--;     a değerini 1 azaltır

        AP sınavlarında a++ ve a-- yanına bir şey yazılmaz tek satır olarak bırakılır
 */



    }
}
