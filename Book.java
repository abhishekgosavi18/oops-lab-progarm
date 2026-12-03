class Book {
    int bookID;
    String title, author;
    double price;

    static int count = 0;

    
    Book(int id, String t, String a, double p) {
        bookID = id;
        title = t;
        author = a;
        price = p;
        count++;
    }


    void display() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs." + price);
    }

  
    void search(int id) {
        if (bookID == id)
            display();
    }

    
    void search(String t) {
        if (title.equalsIgnoreCase(t))
            display();
    }
    Book costlier(Book b) {
        if (price > b.price)
            return this;
        else
            return b;
    }

    
    static void totalBooks() {
        System.out.println("Total Books: " + count);
    }

   
    public static void main(String[] args) {

        
        Book b1 = new Book(101, "Java Programming", "James", 450);
        Book b2 = new Book(102, "Python Basics", "Guido", 550);
        Book b3 = new Book(103, "C Programming", "Dennis", 350);

      
        System.out.println("BOOK DETAILS");
        b1.display();
        System.out.println();
        b2.display();
        System.out.println();
        b3.display();

        
        System.out.println("\nSearch by Book ID:");
        b1.search(101);

        System.out.println("\nSearch by Title:");
        b2.search("Python Basics");

        System.out.println("\nCostlier Book:");
        Book expensive = b1.costlier(b2);
        expensive.display();

        
        System.out.println();
        Book.totalBooks();
    }
}