import java.io.*;
import java.util.Scanner;

public class BookManagementSystem {
    private User currentUser;
    public BookManagementSystem(User currentUser){

        this.currentUser = currentUser;

    }

    public BookManagementSystem() {
    }

    public void run() throws IOException , Exception{
        // Book Management System
        System.out.print("\u001B[36m");
        System.out.println("\n\n\t\tWelCome To The E-Book Management System");

        int flag = 1;
        do {
            Menu();
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();

            switch (choice) {
                case 0: {
                    flag = 0;
                    System.out.print("\u001B[35m");
                    System.out.println("\n\n\n\n\n\t\t\t\t\t<<<Thanks FOr UsInG Our EBoOk ProGRam>>>");
                    break;
                }
                case 1: {
                    //   Book.books.add();
                    System.out.println("Enter No. of Books You Want to Add : ");
                    int p = sc.nextInt();
                    //   ArrayList<Book> books = new ArrayList<>(p);
                    Book[] bookObj = new Book[p];
                    sc.nextLine();
                    int useless = 0;
                    if (new File("Data.dat").exists())
                        readBooksFromFile();

                    for (int i = 0; i < p; i++) {


                        System.out.println("\t\tEnter Data For Book { " + (i + 1) + " }\n");
                        System.out.println("Enter Title of The Book");
                        String title = sc.nextLine();
                        System.out.println("Enter Author of The Book");
                        String author = sc.nextLine();
                        System.out.println("Enter Publisher of The Book");
                        String publisher = sc.nextLine();
                        System.out.println("Enter ISBN of The Book");
                        String isbn = sc.nextLine();
                        System.out.println("Enter Category of The Book");
                        String category = sc.nextLine();
                        System.out.println("Enter Price of The Book");
                        double price = sc.nextDouble();
                        sc.nextLine();
                        bookObj[i] = new Book(title, author, publisher, isbn, category, price);
                        useless++;
                        //   Book.books.add(bookObj[i]);
                        Book.add(bookObj[i]);
                    }

                    writeBooksToFile();
                    Book.books.clear();
                    System.out.print("\u001B[32m");
                    System.out.println(useless + " Books Has Been Added Successfully..! :)");
                    System.out.print("\u001B[0m");
                    break;
                }
                case 2: {
                    System.out.print("\u001B[35m");
                    System.out.println("Here Is The List of Available Books...!");
                    System.out.print("\u001B[0m");
                    displayBooks();
                    Book.books.clear();
                    System.out.println("\tEnter No. of Books You Want to Delete..!");
                    int no = sc.nextInt();
                    //sc.nextLine();
                    // ArrayList<Book> book1;
                    if (new File("Data.dat").exists())
                        readBooksFromFile();
                    sc.nextLine();


                    for (int u = 0; u < no; u++) {
                        //Reading through file

                        //will display books to ease deleting books..!

                        //read from file and store it into array list..!
                        String O = "<<..Enter Book Title To Delete Book {" + (u+1) + "}..>>";
                        timeLoop(O);
                        //  System.out.println("Enter Book Title To Delete That Book..!");
                        String bookTitle = sc.nextLine();
                        Book.remove(bookTitle);
                        // deleteBookFromFile(bookTitle,Book.books);
                        //might get ISBN to delete Book..!
                        //  if(bookTitle.compareTo(//pass name of whole arraylist in which data is being stored)){

                    }
                    writeBooksToFile();
                    Book.books.clear();


                    break;
                }

                case 3: {
                    sc.nextLine();
                    Book.books.clear();
                    //  ArrayList<Book> book3 = new ArrayList<>();
                    if (new File("Data.dat").exists())
                        readBooksFromFile();

                    // sc.nextLine();
                    System.out.println("!..Enter Book ISBN to Update That Book..!");
                    String isbnBook = sc.nextLine();
                    String Ooo = "Searching For The Book..";
                    timeLoop(Ooo);

                    int inIf = 0;
                    // System.out.println("ISBN of book3.get(i): " + Book.books.get(1).getISBN());
                    for (int i = 0; i < Book.books.size(); i++) {
                        //       System.out.println("isbnBook: " + isbnBook);
                        //       System.out.println("ISBN of book3.get(i): " + Book.books.get(i).getISBN());

                        if (isbnBook.compareTo(Book.books.get(i).getISBN()) == 0) {
                            inIf = 1;
                            Delay();

                            String Oo = "\n\n!..The Book With The ISBN \"" + isbnBook + "\" Has Been Found..!\n\n";
                            timeLoop(Oo);
                            //  System.out.println("\n\n!..The Book With The ISBN \"" + isbnBook + "\" Has Been Found..!\n\n");
                            //    Delay();
                            System.out.print("\u001B[30m");
                            System.out.println("\t!..Enter Book Details To Update that Book..!\n");
                            System.out.print("\u001B[0m");
                            System.out.println("Enter Title of The Book");
                            String title = sc.nextLine();
                            System.out.println("Enter Author of The Book");
                            String author = sc.nextLine();
                            System.out.println("Enter Publisher of The Book");
                            String publisher = sc.nextLine();
                            System.out.println("Enter ISBN of The Book");
                            String isbn = sc.nextLine();
                            System.out.println("Enter Category of The Book");
                            String category = sc.nextLine();
                            System.out.println("Enter Price of The Book");
                            double price = sc.nextDouble();
                            sc.nextLine();
                            // Book.books.add(i,(new Book(title,author,publisher,isbn,category,price)));
                            Book.update(isbnBook, (new Book(title, author, publisher, isbn, category, price)));
                            System.out.print("\u001B[32m");
                            System.out.println("!..Book Has Been Updated Successfully");
                            System.out.print("\u001B[0m");
                            writeBooksToFile();
                            Book.books.clear();
                            //  break;
                        } else if (inIf == 1) {
                            System.out.print("\u001B[31m");
                            System.out.println("!..The Book With The ISBN \"" + isbnBook + "\" Has Been \"Not\" Found..!");
                            System.out.print("\u001B[0m");
                            break;
                        }

                    }

                    break;
                }
                case 4: {
                    displayBooks();
                    Book.books.clear();
                    //Can read from file..!
                    //then store that into array list then that array will pass in for : each loop..!

                    break;
                }
                case 5:{
                    Order_Customer OC=new Order_Customer();
                    System.out.println("Here are the details of ordered books : ");
                    OC.read_Order();
                    break;
                }
                default: {
                    System.out.println("You Enter Wrong Choice..!");


                }
            }
        } while (flag != 0);

    }


    static void writeBooksToFile() throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Data.dat"));
        for (Book book : Book.books) {
            oos.writeObject(book);
        }
        oos.close();
    }

   public static void readBooksFromFile() throws IOException, ClassNotFoundException {
        try {
            FileInputStream fis = new FileInputStream("Data.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            while (fis.available() > 0) {
                Book.books.add((Book) ois.readObject());
            }
            ois.close();

        } catch (EOFException q) {
            q.getMessage();
        }

    }


    static void Menu() {
       // System.out.print("\u001B[36m");
        System.out.println("\t\t\t\tChoose Option..!!");
        System.out.println("----------------------------------");
        System.out.println("|  Enter 1 to Add Book            | ");
        System.out.println("|  Enter 2 to Delete Book         | ");
        System.out.println("|  Enter 3 to update Book         | ");
        System.out.println("|  Enter 4 to Display Books       | ");
        System.out.println("|  Enter 5 to Display orders      | ");
        System.out.println("|  Enter 0 to Terminate Program   | ");
        System.out.println("-----------------------------------");
        System.out.print("\u001B[0m");

    }


    public void displayBooks() throws Exception {
        System.out.println("Available Books:\n");
        //ArrayList<Book> books = readBooksFromFile();
        try {
            readBooksFromFile();
            if (Book.books.isEmpty()) {
                System.out.print("\u001B[31m");
                System.out.println("\t\t\t\t!..No Book Available..!");
                System.out.print("\u001B[0m");

            } else for (Book book : Book.books) {
                if (book != null) {
                    System.out.println("Title: " + book.getTitle());
                    System.out.println("Author: " + book.getAuthor());
                    System.out.println("ISBN: " + book.getISBN());
                    System.out.println("Price: $" + book.getPrice());
                    System.out.println("-------------------------");
                }
            }
        } catch (FileNotFoundException | EOFException e) {
            System.out.println(e.getMessage());
            System.out.println("!..File Doesn't Exist Yet..!");
        }

    }



    static void Exit() {
        //Exit From Program
    }


    static public void Delay() {
        try {
            Thread.sleep(1000 * 2); // Add a delay of 1 second
        } catch (InterruptedException e) {
            // Handle the exception
            e.printStackTrace();
        }

    }

    static void timeLoop(String message) {
        try {
            for (char c : message.toCharArray()) {

                System.out.print(c);
                Thread.sleep(100);
            }
            System.out.println();
        } catch (InterruptedException e) {
            e.getMessage();
        }
    }
}


