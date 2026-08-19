import java.util.Scanner;

class Current{
    static int units;
    static double bill;
    static void calculate(){
        if(units <= 100){
        bill=units*2;
        }
        else if(units<=200){
            bill=(units*2)+((units-100)*3);
        }
        
        

        else{
            bill=(100*2)+(100*3)+((units-200)*5);
    }
    }

    static void dispaly(){
        System.out.println("cuurent units:"+units);
        System.out.println("current bill"+bill);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the units");
        units=sc.nextInt();
        calculate();
        dispaly();
    }

}