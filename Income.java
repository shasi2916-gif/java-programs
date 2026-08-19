import java.util.Scanner;
class Income{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the income:");
        int income=sc.nextInt();
        
        double tax=0;
        
        if(income<250000){
            System.out.println("you have a no tax");
        }
        else if(income>250000 && income<=500000){
            System.out.println("it have a 5%tax");
            tax= 500000*0.05;
            System.out.println("tax"+tax);

        }
        else if (income>=500001 && income<=1000000) {
            System.out.println("you hava a tax 20%");
            tax=income*0.20;
            System.out.println("tax:"+tax);
            
        }
        else if(income>1000000){
            System.out.println("you have a tax of 30%");
            tax=income*0.30;
            System.out.println("tax"+tax);
        }

        else{
            
            System.out.println("no tax");
        }
    }
}