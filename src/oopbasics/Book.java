package oopbasics;

public class Book {
    //Book class-ı yarat.
    //Field-lər: title (String), author (String), price (double).
    //Üç constructor yaz:
    //1) No-args constructor: default dəyərlər versin (title = &quot;Naməlum&quot;, author = &quot;Naməlum&quot;, price
    //= 0.0)
    //2) Yalnız title qəbul edən constructor
    //3) Hər üç field-i qəbul edən constructor
    //Constructor chaining istifadə et: no-args constructor this() ilə tam parametrli constructor-u
    //çağırsın.
    //displayInfo() method-u yaz ki, kitabın bütün məlumatlarını bir sətirdə çap etsin.
    //Main də hər üç constructor ilə ayrı-ayrı Book obyekti yarat və displayInfo() çağır.
    private String title;
    private String author;
    private double price;
    public Book (){
        this("Namelum","Namelum",0.0);
    }
    public Book (String title){
        this(title,"Namelum",0.0);

    }
    public Book(String title,String author,double price){
        this.title=title;
        this.author=author;
        this.price=price;
    }
    public void displayInfo(){
        System.out.println(title);
        System.out.println(author);
        System.out.println(price);
    }
}
