package day05;

public class P01_methodOlusturma {

    public static int sayilariTopla(int a,int b){
        int c=a+b;
        return c;

    }


    static void main() {
        String isim="Emir";

        System.out.println(isim.toLowerCase());
        System.out.println(isim.toUpperCase());
        System.out.println(isim.length());
        System.out.println(isim.charAt(2));

        System.out.println(sayilariTopla(12, 18));
        System.out.println(Integer.MIN_VALUE);



    }
}
