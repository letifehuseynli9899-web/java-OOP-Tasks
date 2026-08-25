package ExceptionHandling;

public class FileReadValidation {
    //faylOxu(String ad) adli metod yazin. Metod throws Exception yazsin ve eger ad boşdursa throw new
    //Exception("Fayl adi boş ola bilmez") atsin. main metodunda bu metodu cagir ve try-catch ile tutun.
    public static void faylOxu(String ad) throws Exception{
        if (ad==null||ad.trim().isEmpty()){             //ad.trim().isEmpty()
            throw new Exception("fayl adi bos olmaz");
        }else{
            System.out.println(ad);
        }
    }

    public static void main(String[] args) {
        try{
            faylOxu("salam");
        }catch (Exception e){
            System.out.println("Xeta");
        }try{
            faylOxu(" ");
        } catch (Exception e) {
            System.out.println("Xeta");
        }
    }
}
