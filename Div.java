import java.util.Scanner;
class Div{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        int number=sc.nextInt();
        
        if(number%5==0){
            System.out.println("it is divisible by the 5");
        }
        else if(number%11==0){
            System.out.println("it is divisible by the 11");
        }
        else{
            System.out.println("the number is not divisible by the 5 & 11");
            sc.close();
        }
    }
}