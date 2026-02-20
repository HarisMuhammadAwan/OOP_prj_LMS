import java.util.ArrayList;

public class Item {
    private Book book;
    private int quantity;
    static ArrayList<Item> item = new ArrayList<>();

    public Item(Book book, int quantity) {
        this.book = book;
        this.quantity = quantity;
    }

    public Book getBook() {
        return book;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return book.getPrice() * quantity;
    }
}
