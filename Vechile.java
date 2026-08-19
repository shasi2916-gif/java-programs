class  Vech{
    static void startengine(){
    System.out.println("engine is stared:");
    }
}
class Car extends Vech{
    static void  driven(){
        System.out.println("caris started:");
    }

}
public class Vechile{
    public static void main(String[] args){
        Car car=new Car();
        car.startengine();
        car.driven();
    }

}