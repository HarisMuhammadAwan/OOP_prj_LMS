import java.io.Serializable;
import java.util.ArrayList;

public class Book implements Serializable {


        private String title;
        private String author;
        private String publisher;
        private String ISBN;
        private String category;
        private double price;
        static ArrayList<Book> books = new ArrayList<>();
    //    public ArrayList<Book> bks = new ArrayList<>();
        public Book(){

        }

    public Book(String title, String author, String publisher, String ISBN, String category, double price) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.ISBN = ISBN;
        this.category = category;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getISBN() {
        return ISBN;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    static void add(Book book)
    {
        books.add(book);
    }

    static void update(String ISBN, Book book)
    {

        int index=0;

        for (int i = 0; i < books.size(); i++) {

            if (Book.books.get(i).getISBN().compareTo(ISBN) == 0)
            {
                index=i;
                break;
            }

        }

        books.set(index,book);

    }
    static void remove(String Title)
    {
        int flag=0;


        for (int i = 0; i < books.size(); i++) {

            if(Title.compareTo(books.get(i).getTitle()) == 0)
            {
                books.remove(i);
                System.out.print("\u001B[32m");
                String Isbn = "!..Book With The Title \""+ Title + "\"Has Been Removed..!";
           //     System.out.println("!..Book With The ISBN \""+ ISBN + "\"Has Been Removed..!");
                BookManagementSystem.timeLoop(Isbn);
                System.out.print("\u001B[0m");
                flag=1;
                break;
            }
        }
        if(flag==0) {
            System.out.print("\u001B[31m");
            String noIsbn = "!..Book With The Title \""+ Title + "\" Has Been Removed..!";
            BookManagementSystem.timeLoop(noIsbn);
            //   System.out.println("!..Book Has Not Been Found/Removed..!");
            System.out.print("\u001B[0m");
        }

    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publisher='" + publisher + '\'' +
                ", ISBN='" + ISBN + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                '}';
    }
}
