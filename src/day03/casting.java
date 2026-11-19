package day03;

public class casting {
    static void main() {
        // iki slash tek satırlık kod yazmaya yarar
        /*
        slash * ile başlayıp *slash ile biten yorumda ise
        birden fazla satır yorum olarak eklenir
        bu kullanım yorum, tavsiye, bilgi yazmak için kullanılır
        sistem bunları kod olarak görmez ve derlemez
         */


        //Casting
 /*
        Değer değiştirmek için kullanılır.
        yani int olan bir değerin double olarak alınmasını sağlar
        ya da double olarak alınan bir sonucu veya değeri int olarak kullanmaya
        olanak sağlar

  */
        int a = 0;
        double b = 3.99;
        a = (int) b;
        System.out.println(a);
        //casting olayında değişkenin türü değiştirilir amaç budur.
        // casting olayında double değer int değere dönüşürse yuvarlama yapılmaz.
        // virgülden sonrası silinir

        int yazili1=80;
        int yazili2=95;
        double ortalama=((double)yazili1+yazili2)/2;
        System.out.println("Ortalama: "+ortalama);


    }
}
