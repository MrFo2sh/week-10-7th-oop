public class Car extends Vehicle {

    public Car(String name, int year){
        super(name ,year);
    }
    @Override
    public void start(){
        System.out.println("Car started.");
    }
}
