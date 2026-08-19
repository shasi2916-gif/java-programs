import java.util.Scanner;
 class Salary{
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        int number=sc.nextInt();
        double bonus;
        System.out.println(number);
        if(number>=50000){
            System.out.println("salary is invremented by a 10% ");
            bonus=number*0.10;
            System.out.println("total:"+(number+bonus));
              }
              else {
              System.out.println("salary incremented by 5%");
              bonus=number*0.05;
              System.out.println("total:"+(number+bonus));
              }
              
                }
        }

    
 