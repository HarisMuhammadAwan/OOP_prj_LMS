import java.io.*;
import java.util.Collections;
import java.util.Scanner;

public class Order_Customer implements Serializable {
Scanner sc =new Scanner(System.in);
BookManagementSystem BMS=new BookManagementSystem();
Book bk=new Book();
public void customer_run() throws Exception {
    int r=0;
    while(r!=1){
    Menu3();
    int z=sc.nextInt();
    switch (z) {
        case 2:
            buy();
            break;
        case 3:
            BMS.displayBooks();
            break;
        case 0:
            r = 1;
    }

    }
}
    public void buy() throws IOException, ClassNotFoundException {
        System.out.println("Enter the name of the Book you want to buy");
        sc.nextLine(); // Consume newline character
        String buy_name = sc.nextLine();
        BMS.readBooksFromFile();
        for (int i = 0; i < Book.books.size(); i++) {
            ObjectOutputStream os = null;
            if (buy_name.compareTo(Book.books.get(i).getTitle()) == 0) {
                // write_Order();
                FileOutputStream FOS = new FileOutputStream("OrderBook.dat");
              ObjectOutputStream  oos = new ObjectOutputStream(FOS);
                    oos.writeObject(Book.books.get(i));
                oos.close();
               // remove(buy_name);
                System.out.println("Your order has been placed Successfully");
            }

        }
            }


  /*  public void buy() throws IOException, ClassNotFoundException {
    System.out.println("Enter the name of Book you want to buy");
    String buy_name=sc.nextLine();
    BMS.readBooksFromFile();
        for (int i = 0; i < Book.books.size(); i++) {
           if(buy_name.compareTo(Book.books.get(i).getTitle())==0){
               write_Order();
           }
           }

            }*/



   // FileWriter fw = new FileWriter("order.txt", true);
   // BufferedWriter bw = new BufferedWriter(fw);
    //bw.write(String.valueOf(bk.books));
   // bw.newLine();
   // bw.close();
public void read_Order() throws IOException {{
        try {
            FileInputStream fs = new FileInputStream("OrderBook.dat");
            ObjectInputStream ois = new ObjectInputStream(fs);
            int i = 0; // Move the declaration and initialization outside the while loop
            try {
                while (true) {
                    Book book = (Book) ois.readObject();
                    System.out.println(book);
                    i++; // Increment i for each object
                }
            } catch (EOFException e) {
                // Reached end of file
            }
            ois.close();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }


  /*  try {
        FileInputStream fs = new FileInputStream("OrderBook.dat");
        ObjectInputStream ois = new ObjectInputStream(fs);
        while (fs.available() > 0) {
            int i=0;
          //  System.out.println( Book.books.add((Book) ois.readObject()));
            System.out.println( Book.books.get(i));
            i++;
        }
        ois.close();

    } catch (EOFException q) {
        q.getMessage();
    }*/


    //BufferedReader br= new BufferedReader(new FileReader("order.txt"));
        //String line;
        // while ((line = br.readLine()) != null) {
        //  System.out.println(line);
    }
    static void removeBook_order(String Title)
    {
        int flag=0;


        for (int i = 0; i < Book.books.size(); i++) {

            if(Title.compareTo(Book.books.get(i).getTitle()) == 0)
            { Book.books.remove(i);
                flag=1;
                break;
            }
        }

    }
    static void Menu3() {
        // System.out.print("\u001B[36m");
        System.out.println("\t\t\t\tChoose Option..!!");
        System.out.println("----------------------------------");
        System.out.println("|  Enter 1 to search for a Book         | ");
        System.out.println("|  Enter 2 to buy a Book                | ");
        System.out.println("|  Enter 3 to Display available Books   | ");
        System.out.println("|  Enter 0 to terminate                 | ");
        System.out.println("----------------------------------");
        System.out.print("\u001B[0m");

    }

}
