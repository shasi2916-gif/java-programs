class Vechile{
    String Brand;
    
    Vechile(String Brand){
        this.Brand=Brand;
    }
    void brand(){
        System.out.println("brand namae tyoto"+Brand);
    }
}
class Car extends Vechile{
int  nums;
  Car(String brand,int nums){
    super(brand);
    this.nums=nums;

}
@Override
void  brand(){
    super.brand();
    System.out.println("nums is excuted"+nums);
}
}
public class Hello{
    public static void main(String[] args){
        Car car=new Car("toyoto",10);
        car.brand();
        
    }
}