import java.util.Random;
import java.util.Scanner;

class Ticket{
     static String Ticketid;
     static void generateTicket(){
        Random random=new Random();
        int number =100000+random.nextInt(900000);
        Ticketid="SR"+number;
     } 
     static void printtickets(String name,String destination){
        System.out.println("\n-----Ticket Deatils:");
        System.out.println(" Name:"+name);
        System.out.println("destination:"+destination);
        System.out.println("Ticketid:  "+Ticketid);
     }
     static void validateticket(String id){
        if(id.equals(Ticketid)){
            System.out.println("it is a valid ticket:");

        }
        else{
            System.out.println("it is not a valid tickets");

        }
     }
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            System.out.println("enter the name :");
            String name=sc.nextLine();
            System.out.println("enter the destination:");
            String destination=sc.nextLine();
            generateTicket();
            printtickets(name,destination);
            System.out.println("enter ticket id:");
            String id=sc.nextLine();
            validateticket(id);
            



        }
     }
