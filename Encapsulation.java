import java.util.Scanner;
 class Account{
    private  String Accountholdername;
    private long Accountnumber;
    private double Balance;

 
 Account (String Accountholdername,long Accountnumber,double Balance){
    this.Accountholdername = Accountholdername;
    this.Accountnumber=Accountnumber;
    this.Balance=Balance;


 }
 
 public void SetAccountholdername( String Accountholdername){
  this.Accountholdername=Accountholdername;
 }
 public void deposite(int ammount){
    if(ammount>0){
        Balance=Balance+ammount;
        System.out.println("the ammount successfully excuted in to account Total ammount:"+Balance);
    }
    else{
        System.out.println("invalid deposite ");
    }

 }
 public void withdraw(double ammount){
    if(ammount<=0){
        System.out.println("invalid withdraw");

    }
    else if(ammount>Balance){
        System.out.println("infussient Balance");
    }
    else{
        Balance=Balance-ammount;
        System.out.println("total ammount "+Balance);
    }
 }
 public double GetBalance(){
 return Balance;

 }
 public void display(){
    System.out.println("------account Deatils-------");
    System.out.println(" account holder name:"+Accountholdername);
    System.out.println(" accoount number"+Accountnumber);
    System.out.println("total Balacne:"+Balance);
 }

 }
 public class Encapsulation{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Account Ac=new Account("shasi",123456789,10000);
        System.out.println("Enter  the deposite ammount:");
        int Ammount=sc.nextInt();
        Ac.deposite(Ammount);
        System.out.println("enter the withdraw ammount:");
        double withdraw=sc.nextDouble();
        Ac.withdraw(withdraw);
        System.out.println("current Balance:"+ Ac.GetBalance());
          sc.nextLine();
    System.out.println("enter the account holder name:");
    String newname=sc.nextLine();
    Ac.SetAccountholdername(newname);
    Ac.display();
        
    }
 }