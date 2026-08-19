import java.util.Scanner;
public class Main {
 public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.printf("What is your name?");
        String name=sc.nextLine();
        System.out.print(name);
        System.out.printf("Hello %s.how old are you"  ,   name);
        int age=sc.nextInt();
        sc.nextLine();
        System.out.printf("%d it is an excellent age to start learing ",age);
        System.out.println("which languege");
        String lang=sc.nextLine();
        System.out.printf("%s swhich langue is better bro",lang);
        sc.close();
    
    }
}