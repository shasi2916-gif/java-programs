import java.util.Scanner;
class Cash{
    public static void main(String[] args){
        Scanner  sc=new Scanner(System.in);
        Double ammount=100000.0;
        int x=0;
        System.out.println("operator(checkBalance,deposit,withdraw,Exit):");
        char menu=sc.next().charAt(0);
        switch(menu){
        case 'c':
            System.out.println("total ammount:"+ammount);
            break;
            case 'd':
                System.out.println("enter the deposite  ammount:");
                double deposite=sc.nextDouble();
                ammount=ammount+deposite;
                System.out.println("total ammount:"+ammount);
                break;
                case 'w':
                System.out.println("enter the withdraw ammount:");
                double withdraw=sc.nextDouble();
                if(withdraw>ammount){
                    System.out.println("insufficent balanece");
                    
                }
                else {
                    ammount=ammount-withdraw;
                    System.out.println("total ammoun balance" +ammount);
                }
                break;
                case 'E':
                    System.out.println("thankyo;u visiting the Bank");
        
                default:
                    System.out.println("invalid");
                break;



            

        };
            }
}
