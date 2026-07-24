

public class Book {
    String title;
    String author;
    double price;

    Book(String title, String author, double price)
    {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void displayBook()
    {
        System.out.println("Title: "+title+"\nAuthor :"+author +"\nPrice: "+price);
    }

    public static void main(String[] args) {
        Book book1 = new Book("Java Programming","James Gosling", 599.99);
        Book book2 = new Book("Clean Code","Robert Martin", 750.00);
        Book book3 = new Book("The Alchemist","Paulo Coelo", 299.00);

        book1.displayBook();
        book2.displayBook();
        book3.displayBook();
    }
}
