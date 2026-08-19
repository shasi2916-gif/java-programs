import java.util.Scanner;
class Cal{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter th x value:");
        int x=sc.nextInt();
        System.out.println("entre the y value:");
        int y=sc.nextInt();
        int result=0;
        System.out.println("enter the operator(+,-,*,%):");
        char name=sc.next().charAt(0);
        
            result =switch(name){
            case'+'->x+y;
            
            case'-'->x-y;
            case'*'->x*y;
            case'%'->x%y;
            default->0;

            
            };
            System.out.println("result:"+result);
        }


    }
