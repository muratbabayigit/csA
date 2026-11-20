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

        int yazili1 = 80;
        int yazili2 = 95;
        double ortalama = ((double) yazili1 + yazili2) / 2;
        System.out.println("Ortalama: " + ortalama);

   /*
            (int) 3.99 ------> 3        virgülden sonrası atıldı
            (double) 7/2 -----> 3.5     önce 7yi 7.0 yapıp 2'ye böldü
            (double) (7/2)----> 3.0     önce int 7'yi int 2'ye bölüp 3 buluyor onu double yapıyor
            int a = 5.0 ------> CTE     Hata Verir
    */
        int x = 7;
        int y = 2;
        System.out.println((double) 7 / 2);  // 3.5
        System.out.println((double) (7 / 2));  // 3.0



    }
}
