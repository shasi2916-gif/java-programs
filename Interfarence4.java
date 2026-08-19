interface Fly{
    void fly();

}
interface  Driven{
    void driven();
}

  class Car implements Fly,Driven{
   
        
    
public void fly(){
    System.out.println("bird flying");
}
public void driven(){
    System.out.println("cardiving ");
}


}
public class Interfarence4{
    public static void main(String[] args){
   Car car=new Car();
   car.fly();
   car.driven();
    }
}
