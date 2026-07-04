package oopbasics;

public class BookTask {
    public static void main(String[] args) {
        Book book1=new Book();
        Book book2=new Book("Java Programming");
        Book book3=new Book("Clean Code","robert C.martin",50);
        book1.displayInfo();
        book2.displayInfo();
        book3.displayInfo();
    }
}
