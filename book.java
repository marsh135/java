public class book {
    private String title;
    private String author;
    private int numPages;
    public static int numBooks = 0;

    public static void main(String[] args)
    {
        book myBook = new book("1984", "George Orwell", 328);
        book bensBook =  new book("Harry Potter", "J.K. Rowling", 223);
        book book1 = new book("To Kill a Mockingbird", "Harper Lee", 281);
        book book2 = new book("The Great Gatsby", "F. Scott Fitzgerald", 180);
        book book3 = new book("Moby-Dick", "Herman Melville", 585);
        book book4 = new book("Pride and Prejudice", "Jane Austen", 279);
        book book5 = new book("Brave New World", "Aldous Huxley", 311);
        book book6 = new book("The Catcher in the Rye", "J.D. Salinger", 277);
        book book7 = new book("The Lord of the Rings", "J.R.R. Tolkien", 1178);
        book book8 = new book("The Alchemist", "Paulo Coelho", 208);
        book book9 = new book("The Lion, the Witch and the Wardrobe", "C.S. Lewis", 208);
        book book10 = new book("The Road", "Cormac McCarthy", 287);
        System.out.println(myBook.getSummary());
        myBook.read();
        System.out.println("Is the book long? " + myBook.isLong());
        System.out.println(bensBook.getSummary());
        System.out.println("Ben's book is long? " + bensBook.isLong());
        System.out.print("Total number of books: " + numBooks);
    }


    public book(){
        this.title = "Unknown";
        this.author = "Unknown";
        this.numPages = 0;
        numBooks++;
    }


    public book(String title, String author, int numPages)
    {
        this.title = title;
        this.author = author;
        this.numPages = numPages;
        numBooks++;

    }

    //Mutators


    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setNumPages(int numPages) {
        this.numPages = numPages;
    }



    //Accessors

    public String getTitle()
    {
        return title;
    }

    public String getSummary() {
        return title + " by " +author;
    }

    public int getNumPages() {
        return numPages;
    }
    public boolean isLong() {
        return numPages > 300;
    }


    public void read() {
        System.out.println("Reading " + title + " by " + author);
    }
    
}


class Counter {
    static int count = 0; // shared by all Counter objects
    int id;               // each object gets its own id
}





