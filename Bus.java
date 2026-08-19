import java.util.Scanner;
class Bus{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int seats[]=new int[20];
        int choice;
        do { 
            System.out.println("MENU:");
            System.out.println("1.book,2.cancel,3.diplay the seats");
            choice =sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("enter the number of seats");
                    int book=sc.nextInt();
                    if(book>=1 && book<=20){
                        if(seats[book-1]==0){
                         seats[book-1]=1;
                        
                        
                            System.out.println("set booked succfully😊😊😊😊");
                        }
                            else {
                                System.out.println("aleady booked⏭️⏭️⏭️");

                             }
                    }
                        
                            else{
                                System.out.println("😒😒😒😒");
                            }
                    
                            
                            break;
                            

                            
                    
                    case 2:
                        System.out.println("enter the number seats to cansel");
                        int cancel=sc.nextInt();
                        if(cancel>=1 && cancel<=20){
                            if(seats[cancel-1]==0){
                                seats[cancel-1]=1;
                            
                            System.out.println("set canceled susccfully😒😒😒😒😒");

                            }  
                        else{
                            System.out.println("not cancelled succfully🤣🤣🤣");
                        


                            }}
                            else{
                                System.out.println("invalid❌❌❌");
                            }
                        
                        
                        break;
                        case 3:
                            for(int i=0;i<20;i++){
                                if(seats[i]==0){
                                    System.out.println("avilable sets:"+(i+1)+":showed");
                                }
                                else
                                {
                                    System.out.println("booked seats:"+(i+1)+":showed");
                                }
                            }
                            break;
                            case 4:
                                System.out.println("Thank you");
                                break;
                                default:
                                    System.out.println("inavaid choice:");

            }
            
        } while (choice!=4);
    }
}