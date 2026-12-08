package day05;

public class P04_overloading {
    public static int sayilariTopla(int emir,int aslan){
        int c=emir+aslan;
        return c;
    }

    public static double sayilariTopla(double c, int d){
        double e=c+d;
        return e;
    }

    public static double karesiniAl(int a){
        double b=a*a;
        return b;

    }

    /*
        Bir class içinde aynı isimden birden fazla method olabilir.
        Ancak bir şartı vardır ve bu Şart şudur
        parametre değerlerinin en azından birinintür olarak farklı olması gerekir
        Bu olaya yani parametreleri farklı olan ancak isimleri aynı olan
        metotların çalışmasına Overloading denir

  */

    static void main() {
        System.out.println(sayilariTopla(3, 6));
        System.out.println(sayilariTopla(2.0,3));
        System.out.println(karesiniAl(9));
    }
}
