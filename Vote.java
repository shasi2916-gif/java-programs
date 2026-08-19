import java.util.Scanner;
public class Vote{
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the age");
        int age=sc.nextInt();
        System.out.println(age);
        if(age>=18){
            System.out.println("eligble for vote");
        }
            else{
                System.out.println("not eligible for vote");
                sc.close();
            }
        }

    }
