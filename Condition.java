import java.util.Scanner;

 public class Condition{
    public static void main (String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("enter the number:");
int number=sc.nextInt();
System.out.println(number);

if(number>0){
    System.out.println("it is an positive number");

}
    else if(number<0){
        System.out.println("it is an negative number");
                }
                else{
                    System.out.println("it is an  zero");
                    sc.close();
                }
    }
}
 