package BasicInheritance;

public class PrintedBook extends Book {
    
    protected String publisher;
    
    public PrintedBook(String title, String author, String publisher) {
        super(title, author);
        this.publisher = publisher;
    }
    void printDetails(){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Publisher: " + publisher);
    }

}
