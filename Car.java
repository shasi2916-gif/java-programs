import java.util.Scanner;
class Account{
    String name;
    double Balance;
    Account(String name,double Balance){
        this.name=name;
        this.Balance=Balance;
        
    }
    void deposite(double ammount){
        Balance=Balance+ammount;
        System.out.println(" Total ammount in Account:"+Balance);

    }
    void Withdraw(double ammount){
        if(ammount<=Balance){
        Balance=Balance-ammount;
        System.out.println("Total ammount in account:"+Balance);
        }
        else {
            System.out.println("not withdraw ammount:");
        }

    }
    void display()
    {
        System.out.println("enter the name:"+name);
        System.out.println("enter balance"+Balance);
    }
}
    public class Car{
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            System.out.println("enter the name of account holder:");
            String name=sc.nextLine();
            System.out.println("enter Balance in account:");
            Double Balance=sc.nextDouble();
            Account ac=new Account(name,Balance);
            System.out.println("enter the deposite ammount into account:");
            int deposite=sc.nextInt();
            ac.deposite(deposite);
            System.out.println("enter the withdraw ammaount:");
            double withdraw=sc.nextDouble();
            ac.Withdraw(withdraw);
            
        }
    }
