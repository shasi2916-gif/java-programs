import java.util.Scanner;
class Book{
    private String Bookname;
    private String Authorname;
    private Boolean available;
    Book(String Bookname,String Authorname){
        this.Bookname=Bookname;
        this.Authorname=Authorname;
        this.available=true;
    }
    public void issueBook(){
        if(available)
        {
            available=false;
            System.out.println("the Book is succsfully issued");
        }
        else{
            System.out.println("the Book is not issued succfully");
        }

    }
    public void returnBook(){
        if(!available){
        available=true;
        System.out.println("the Book  is succesufully return");
        }
        else {
            System.out.println("the Book is not rerturn:");
        }
     }
     public void display(){
        System.out.println("-----librery----");
        System.out.println("Bookname"+Bookname);
        System.out.println("Authorname"+Authorname);
        System.out.println("Book is Avialble:"+available);
     }
}
     public class Librarey{
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            Book book=new Book("javaprogrammin","Shasi");
            book.display();
            
            book.issueBook();
            book.display();

            book.display();

            book.returnBook();
            book.display();
        }
     }
     

