import java.util.Scanner;
class Atm{
    public static void main (String[] args){
        
        Scanner sc=new Scanner(System.in);
       
        String name="shasi kumar";
        String password = "s0904";
        System.out.print("enter the username:");
        String username=sc.nextLine();
        System.out.print("enter the password:");
        String pass=sc.nextLine();
       
        if(name.equals(username) && password.equals(pass)){
           

        }
        else{
            System.out.println("username and password  is in correct");

        }
        sc.close();
        
    }
}