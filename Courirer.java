import java.util.Random;
import java.util.Scanner;
class Courirer{
    static String Trackingid;
    static String Status;
    static Scanner sc=new Scanner(System.in);
    static Random rc=new Random();
    static void genearateid(){
        int number=rc.nextInt(9000000)+(1000000);
        Trackingid="SR"+number;


    }
    static void updateStatus(){
        System.out.println("-----couirer----");
        System.out.println("1.order placed ");
        System.out.println("2.order packed");
        System.out.println("3.order arriving");
        System.out.println("4.out of delevery");
        System.out.println("5.enter rcived");
        System.out.println("select option:");
        int chioce=sc.nextInt();

        switch(chioce){
            case 1:
                Status="oder placed";
                break;
                case 2:
                    Status="oder booked";
                    break;
                    case 3:
                        Status ="order arrived";
                        break;
                        case 4:
                            Status="out of delevery";
                            break;
                            case 5:
                                Status="oder recived";
                                break;
                                default:
                                    System.out.println("invalid");
                                    break;
        }
    }
        static void showStatus(){
            System.out.println("tracking id:"+Trackingid);
            System.out.println("oder staus:"+Status);
        }
        static void main(String[] args){
            genearateid();
            updateStatus();
            showStatus();
        }

    }
