import java.util.Scanner;
class Reverse{

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int num=sc.nextInt();
        
        int sum=0;
        int lastdigit;
        while(num>0){
            lastdigit =num%10;
            sum=sum*10+lastdigit;
            num=num/10;
            System.out.println(sum);
            lastdigit++;
            
            
        }
        
    }
}