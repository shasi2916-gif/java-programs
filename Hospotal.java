import java.util.Random;
class Hospotal{
    static int genaratetoken(){
        Random ran=new Random();
        return ran.nextInt(900)+100;

    }
    static void display(int token){
        System.out.println("your hospital token number is :"+token);
    }
    public static void main(String[] args){
        int token=genaratetoken();
        display(token);
    }
}