import java.util.Scanner;
class Palindrome{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string :");
        String str=sc.nextLine();
        String rev="";
        for (int i=str.length()-1;i>=0;i--){
            rev=rev+str.charAt(i);
            System.out.println("rev:"+rev);

        }
        if(rev==rev){
            System.out.println("it is an palindrome");

        }
        else{
            System.out.println("it is not palindrome");
        }
        
    }
    
    
    }
