import java.util.Scanner;
class Bill{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int pizza=250;
        int Burger=120;
        int sandwich=80;
        int coffe=50;
        
        System.out.println("-----menu-----");
        System.out.println("select item");
       System.out.println("1.pizza");
        System.out.println("2.Burger");
        System.out.println("3.Sandwich");
        System.out.println("4.coffe");
        int item=sc.nextInt();
                switch(item){
                    case 1:
                     System.out.println("enter the pizza quantity");
                 int quantity=sc.nextInt();
                
                pizza=pizza*quantity;
                System.out.println("total price:"+pizza);
                break;
                case 2:
                    System.out.println("enter th Barger quantity");
                    quantity=sc.nextInt();
                    Burger=Burger*quantity;
                    System.out.println("total price:"+Burger);
                    break;
                case 3:
                 System.out.println("enter th sandwich quantity");
                    quantity=sc.nextInt();
                    sandwich=sandwich*quantity;
                    System.out.println("total price:"+sandwich);
                    break;
                    case 4:
                     System.out.println("enter th coffe quantity");
                    quantity=sc.nextInt();
                    coffe=coffe*quantity;
                    System.out.println("total price"+coffe);
                    break;
                    default:
                    System.out.println("invalid");


        };

    }}