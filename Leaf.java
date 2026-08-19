import java.util.Scanner;
class Leaf{
    public static void main (String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the year");
        int num=sc.nextInt();
        System.out.println(num);
        if(num%400==0){
            System.out.println("it is a leaf year");
        }
            else if(num%100==0){
                System.out.println("it is not a leaf year");
            }
                else if(num%4==0){
                    System.out.println("it is a leaf year");
                    
                }
                else{
                    System.out.println("it is not a leaf year");
                    sc.close();

                }
            }
        }
    

    
