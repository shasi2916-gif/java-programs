class Divide{
    static void  demo(int a,int b) throws NegativenumberException{
        try {
            
            if(a<0 || b<0){
                throw new NegativenumberException("must bea not negative number");

            }
            int result=a/b;
            System.out.println("resulst"+result);

            
        } catch ( ArithmeticException e) 
        {
            System.out.println("0 is not diveided ");
        }
        finally{
            System.out.println("performthe operarion");
        }

    }


}
public class Exception{
    public static void main(String[] args){
       Divide n=new Divide();
        n.demo(2,0);
        n.demo(-1,8);
    }
}

