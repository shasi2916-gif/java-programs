import java.util.Scanner;
class Numberguessing{
public static void main(String[] args){
    Scanner sc =new Scanner(System.in);
    int secret=9;
    int guess=0;
    while(secret!=guess){
        System.out.println("guess number 1 to 10");
        guess=sc.nextInt();
        if(secret==guess){
            System.out.println("your guess is correct🎉");

        }
        else {
            System.out.println("your guess is wrong❌");
        }

        
        
    }
    sc.close();
    
}
}
