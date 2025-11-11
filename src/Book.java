public class Book {
    String title;
    String author;
    double price;

    public Book(String title, String author ,double price){
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void displayBooks(){
        System.out.println(title + " by " + author + " " + price + " MAD");
    }
}
