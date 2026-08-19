import java.util.Scanner;
class Marks{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first subject marks");
        double num1=sc.nextDouble();
        System.out.println("telugu:"+num1);
        
        System.out.println("enter the second subject marks");
        double num2=sc.nextDouble();
        System.out.println("Hindhi"+num2);
        System.out.println("total marks");
        double num3=num1+num2;
        System.out.println("totalmarks"+num3);
        sc.close();


    }
}
