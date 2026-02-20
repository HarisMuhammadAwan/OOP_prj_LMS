import java.util.ArrayList;
import java.util.Date;
public class Order {
    private ArrayList<Item> items;
    private Date date;
    private double amountPaid;

    // static ArrayList<Order> OrderList = new ArrayList<>();
    public Order(ArrayList<Item> items, double amountPaid) {
        this.items = items;
        this.amountPaid = amountPaid;
        this.date = new Date();
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public void setItems(ArrayList<Item> items) {
        this.items = items;
    }

    public Date getDate() {
        return date;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public double calculateTotalCost() {
        double totalCost = 0;
        for (Item item : items) {
            totalCost += item.getPrice();
        }
        return totalCost;
    }

    @Override
    public String toString() {
        return "Order{" +
                "items=" + items +
                ", date=" + date +
                ", amountPaid=" + amountPaid +
                '}';
    }
    // public String paymentMethod(Payment payment) {
    //    return payment.getPaymentMethod() + " payment has been made successfully.";
    //}
}
