import java.util.Scanner;
public class  Cond{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the first number:");
        int number=sc.nextInt();
        System.out.println(number);
        System.out.println("enter the second number:");
        int number2=sc.nextInt();
        System.out.println(number2);
        System.out.println("enter the third number");
        int number3=sc.nextInt();
        System.out.println(number3);
        if(number>number2){
            System.out.println(number+" it is a large number" );

        }
        else if(number2>number3){

            System.out.println(number2+" it is  a large number");
        }
        else{
            System.out.println(number3+" is large number:");

            sc.close();

        }

    }
}