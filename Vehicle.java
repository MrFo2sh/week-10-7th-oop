public class Vehicle {
    private String brand;
    private int year;

    Vehicle(String brand, int year){
        this.brand = brand;
        this.year = year;
    }

    public void start(){
        System.out.println("Vehicle started.");
    }


    static void printVehicleInfo(Vehicle vehicle){
        System.out.println("Brand: "+ vehicle.brand + ", year: " + vehicle.year);
    }
   
}
