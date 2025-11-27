public class Motorcycle extends Vehicle{
    public void start(){
        System.out.println("Motorcycle started.");
    }

    public Motorcycle(String name, int year){
        super(name ,year);
    }
}