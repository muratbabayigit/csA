package day03;

public class atamaOperatoru {
    static void main() {
   /*
   değişken(variable) atama
    Java da kod içerisinde kullaılacak veriler deüğişkenlere atanır.
    Bu matematikteki yaş problemlerindeki babanın yaşına x demek gibi bir şeydir.
    yani bir sayı kullanılacaksa bu sayı için bir değişken oluşturulur ve
    bu değişkenin içine atama operatörü yoluyla değer konulur.
    Bu değer kodu yazan kişi tarafından değiştirilmedikçe o değişkenin içinde durur
    aynı türden değişkenlerde aynı isimli iki değişken oluşturulamaz

    Eğer biz bir metin kullanacaksak String isimli değişken oluştururuz
    Sayı içeren bir değişken kullancaksak int (veya diğer sayı dataları) kullanılır
    Biz bir sınama değeri kullancaksak(doğru mu/yanlış mı) boolean data türü kullanılır
    bir de ascii karkterleri denilen karakterleri saklayan ya da tek haneli harf ya da
    te basamaklı sayıları saklayan data türü de char data türüdür.

    bir değişken içine data atanırken = operatörü kullanılır. Java da tek = işareti
    eşitlik anlamına gelmez. Tek = kullanılırsa sağındaki değeri
    solundaki değişkenin içine atar

    Data Atama Prosedürü
                        dataTürü dataIsmi = değer yazılır
                        değer yazılan kısma
                        String ifadeler " " arasına yazılır
                        Sayılar direkt yazılır
                        Char ifadeler ' ' arasına yazılır
                        Bolean ifadelerde ise sadece true yada false yazılır

    */
        // Murat Babayiğit - String olduğu için String şeklinde tanımlanır.
        // data
        String name = "Murat";
        String surname = "Babayiğit";

        // kullanıcının yaşı 37 olsun
        int yas = 37;

        //kullanıcın kilosu 76,5
        double weight = 76.5;

        System.out.println("Kullanıcı Bilgileri");
        System.out.println("Adı Soyadı: " + name + " " + surname);
        System.out.println("Yaşı: " + yas);
        System.out.println("Kilosu: " + weight);
        System.out.println("------------------------------------------");

        //Char data türü sadece tek haneli harf ya sayı ile ascii karakterleri saklar

        char a = 'A'; // A
        char b = '7'; // 7
        char d = 100;  // d
        char c = 68; // D

        System.out.println("Char Değerler");
        //variable yazdırmanın kısa yolu soutv

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("d = " + d);











    }
}
