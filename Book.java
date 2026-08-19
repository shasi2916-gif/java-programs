import java.util.Scanner;
public class Book {
static Scanner sc=new Scanner(System.in);
  static  int seats[]=new int[10];
    static void bookTickets(){
        System.out.println("enter the seat number(1-0)");
        int seat=sc.nextInt();
        if(seat<1 || seat>10){
            System.out.println("invalid selection");

        }
        else if(seats[seat-1]==1){
            System.out.println("the seat alredy booked:");

        }
        else{
            seats[seat-1]=1;
            System.out.println("the seat is succfully booked");

        }
    }
    static void cancel(){
        System.out.println("enter the number of seata (1-10)");
        int seat=sc.nextInt();
        if(seat<1 || seat>10){
            System.out.println("invalid choice");
        }
        else if(seats[seat-1]==0){
        System.out.println("the seat is cancel");
      }
      else {
    seats[seat-1]=0;
    System.out.println("the seat is succfully canceled");
   }}
   static void  display(){
    for(int i=0;i<seats.length;i++){
        if(seats[i]==0){
            System.out.println("seats:"+(i+1)+"available");
        }
        else{
            System.out.println("seats:"+(i+1)+"booked");
        }
    }
   }
   public static void main(String[] args){
    int choice;
    System.out.println("----resevation------");
    System.out.println("1.booking:");
    System.out.println("2.cancel:");
    System.out.println("3.dispaly");
    System.out.println("4.exit");

    do { 
        System.out.println("enter the choice:");
        choice = sc.nextInt();
        switch (choice) {
            case 1:
                bookTickets();
                break;
                case 2:
                    cancel();
                    break;
                    case 3:
                        display();
                        break;
                        case 4:
                            System.out.println("Thankyou");
                            break;
            default:
                throw new AssertionError();
        }
    } 
    while (choice!=4);
   }
   }
