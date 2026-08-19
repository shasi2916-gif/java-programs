import java.util.Scanner;
class Railway{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double total=0;
        int price=0;
        
        System.out.println("enter the name:");
        String name=sc.nextLine();
        System.out.println("enter the age:");
        int age=sc.nextInt();
       
        
        System.out.println("enter the ticket type:1.Ac,2.sleeper,3.frist class");
        int tickettype=sc.nextInt();
        switch(tickettype){
            case 1:
        price=1000;
       System.out.println("Ac tickect price:"+price);
            break;
            case 2:
                price=500;
                System.out.println("sleeper price:"+price);
                break;
                case 3:
                    price =200;
                    System.out.println("first class tickeet:"+price);
                    default:
                        System.out.println("invalid selection");
                        break;

        }
       
      
       System.out.println("no of people abeve age 60+");
             int sixtyage=sc.nextInt();

        
        if(age<=5){
            total=0;
            System.out.println("below age no ticket:");
        }
        else if(age>=60){
            
           
        total=sixtyage*price;
        
        total=total-(total*0.3);
        
        }
        else {
             System.out.println("no of people above age 5");
        int  belowsixty=sc.nextInt();
            total=price*belowsixty;
            
        }
        
      
        System.out.println(total);



    }
}