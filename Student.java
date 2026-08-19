import java.util.Scanner;
class Student{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the name of the student:");
        String name=sc.nextLine();
        System.out.print("enter the 1st subject marks:");
        int sub1=sc.nextInt();
         System.out.print("enter the 2nd subject marks:");
        int sub2=sc.nextInt();
         System.out.print("enter the 3rd subject marks:");
        int sub3=sc.nextInt();
         System.out.print("enter the 4rh subject marks:");
        int sub4=sc.nextInt();
         System.out.print("enter the 5th subject marks:");
        int sub5=sc.nextInt();
        int totalmarks=sub1+sub2+sub3+sub4+sub5;
        double percentage=totalmarks/5.0;
        int grade=(int)percentage/10;
        System.out.println("name"+name);
        System.out.println("total marks:"+totalmarks);
        System.out.println("percentage:"+percentage+"%");

        switch(grade){
            case 10:
                System.out.println("A++");
                break;
            case 9:
                System.out.println("A");
                break;
                case 8:
                    System.out.println("B");
                    break;
                    case 7:
                        System.out.println("c");
                        case 6:
                            System.out.println("D");
                            break;
                            case 5:
                                System.out.println("E");
                                break;
                                default:
                                    System.out.println("invalid");
                                    break;
        };
        if (sub1>=35 && sub2>=35 && sub3>=35 && sub4>=35 && sub5>=35){
            System.out.println("sudent pass");
        }
        else {
            System.out.println("student fail");
        }
        
        

    }
}