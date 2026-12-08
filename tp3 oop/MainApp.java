public class MainApp {
public static void prinsummery(Book b){
System.out.println("["+b.getYear()+"]"+b.getTitle()+"--"+b.getPrice()+" DA");
   
}
  public static void main(String[] args) {

        // A. Create book1 via the PARAMETERIZED constructor
        Book book1 = new Book(" claen code", "Robert C. Martin", 3200.0, 2008, 464);

        // B. Create book2 via the DEFAULT constructor + setters
        Book book2 = new Book();

        book2.setTitle("Effective Java");
        book2.setAuthor("Joshua Bloch");
        book2.setPrice(4500.0);
        book2.setYear(2018);
book2.setPage(68);

        // C. Display both books
        System.out.println("=== Book 1 ===");
        book1.displayInfo();

        System.out.println("=== Book 2 ===");
        book2.displayInfo();

        // D. Test validation (these values should be rejected)
       System.out.println("\n--- Testing validation ---");

        book1.setPrice(-500.0);
        book1.setYear(1200);
        book1.setTitle(" ");
        book1.setAuthor(null);

        // E. Valid changes should be accepted
        book1.setPrice(2900.0);

        System.out.println("\n=== Book 1 after valid price update ===");
        book1.displayInfo();
 
        // F. Test isRecent() behavior
        System.out.println("Is Book 1 recent? " + book1.isRecent());
        System.out.println("Is Book 2 recent? " + book2.isRecent());

        // G. Create a copy of book1
        Book book3 = new Book(book1.getTitle(), book1.getAuthor(), 23, book1.getYear(), book1.getPage());

        book3.setTitle("Clean Code (2nd Edition)");

        System.out.println("\n=== Book 3 (copy of Book 1) ===");
        book3.displayInfo();

Book book4 =new Book (" oop", " idris ", 40000.0 , 2026 , 35 );
 book4.displayInfo();

        System.out.println(Book.getBookCount());
       
book4.setPage(0);
book4.setPage(-10);
book4.setYear(2050);
        System.out.println(" pages for Book 4: " + book4.getPage()); 
 System.out.println("year for Book 4: " + book4.getYear()); 

 System.out.println(book1.getTitle() + " is a long?" + book1.islongbook());
 System.out.println(book2.getTitle() + " is a long?" + book2.islongbook());
   System.out.println(book3.getTitle() + " is a long?" + book3.islongbook());          
 System.out.println(book4.getTitle() + " is a long?" + book4.islongbook());

 Book book5 = new Book("ALGORITHMS","ahmed");

 book5.displayInfo();
 
 prinsummery(book1);
prinsummery(book2);
prinsummery(book3);
prinsummery(book4);
prinsummery(book5);
Book.resetCounter();
System.out.println(Book.getBookCount());// it belongs to the holle class not to an object
Book bad=new Book("", null,-100,1200,0);// i add pages 
// we use setters insiden constructor to check whether the values are valid or not

}
}




  

