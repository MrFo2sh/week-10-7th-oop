import java.util.ArrayList;

public class Program{
    public static void main(String[] args) {

        ArrayList<Vehicle> list = new ArrayList<Vehicle>();



        Vehicle v1 = new Vehicle("Banana boat",2021);
        Vehicle c1 = new Car("toyota", 2020);
        Vehicle m1 = new Motorcycle("yamaha", 2020);
        Vehicle b1 = new Bicycle("trinx", 2020);


        list.add(v1);
        list.add(c1);
        list.add(m1);
        list.add(b1);

        Vehicle.printVehicleInfo(m1);



        for(Vehicle v : list)
            v.start();

        for(Vehicle v : list)
            Vehicle.printVehicleInfo(v);
        


        // v1.start();
        // c1.start();
        // m1.start();
    }

}