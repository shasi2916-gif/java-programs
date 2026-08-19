class Vechile{
    String name="BMW";
    void start(){
        System.out.println("engine is s tared");
    }
}
class Bikes extends Vechile{
    int numdoors=4;
    void honk(){
        System.out.println("car horon bloews");
    }
}
class Car extends Vechile{
    boolean hashcarries=false;
    void ring(){
        System.out.println("car rings  horun bro ");
    }
 }
 public class Inheriatance3{
    public static void main(String[] args){
        Bikes bk=new Bikes();
        bk.start();
        bk.honk();
        Car car=new Car();
        car.start();
        car.ring();
    }
 }