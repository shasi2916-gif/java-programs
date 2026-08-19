import java.util.Scanner;
public class Pal{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        int org=n;
        int rev=0;
        while(n>9){
            int r=n%10;
            rev=rev+r;
            n=(n/10)+(n%10);
        }
        
          System.out.println("answer"+n);
          
}
}