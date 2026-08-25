package ExceptionHandling;

public class PriceValidation {
    public static void qiymetYoxla(int qiymet){
        //qiymetYoxla(int qiymet) adli metod yazin. Eger qiymet 0-dan kicikdirse throw new
        //IllegalArgumentException("Qiymet menfi ola bilmez") atin. Eks halda "Qiymet duzgundur" cap et.
        //main metodunda bu metodu iki defe cagir, biri duz (meselen 50), biri sehv (meselen -10),
        //hamisini try-catch ile ehate edin.
        if (qiymet<0){
            throw new IllegalArgumentException("Qiymet menfi ola bilmez");
        }else{
            System.out.println("qiymet duzgundur");
        }

    }

    public static void main(String[] args) {
        try{
            qiymetYoxla(50);

        }catch (IllegalArgumentException e){
            System.out.println("Xeta ");
        }

        try {
            qiymetYoxla(-10);
        }catch (IllegalArgumentException e){
            System.out.println("Xeta ");
        }
    }
}
