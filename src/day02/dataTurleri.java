package day02;

public class dataTurleri {
    static void main() {
        //String:  içerisinde metin barındıran data türüdür

        String name = "Ermir Eymen";
        String surname = "Sümer";

        System.out.println(name + " " + surname);

        //boolean: Bir durumu doğru/yanlış şeklinde kontrol eder

        //numbers

        // byte(8bit)[128] < short(16bit) < int (32bit) < long(64bit) < float < double

        // byte,short,int,long: tam sayıyı ifade eder.
        // float ve double ondalıklı sayıyı ifade eder.

        System.out.println(Integer.MAX_VALUE);
        int maxDeger=2147483647;
        System.out.println(Byte.MAX_VALUE);
        System.out.println(Short.MIN_VALUE);
        System.out.println(Long.MAX_VALUE);
        System.out.println(Double.MAX_VALUE);

        int age=16;
        double mass=42.3;

        System.out.println("\tAdı: "+name+"\n\tSoyadı:"+surname+"\n\tYaşı:"+age+"\n\tKilosu:"+mass);


    }
}
