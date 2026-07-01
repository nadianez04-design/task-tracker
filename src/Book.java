public class Book {
    String title;
    String author;
    Book(String title, String author){
        this.title  = title;
        this.author = author;
    }
    void printInfo(){
        System.out.println("Книга: " + title + ", " + "автор: " + author);
    }
}
