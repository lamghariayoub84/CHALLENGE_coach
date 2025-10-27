import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(new Car("Toyota", "Corolla", 2022));
        vehicles.add(new Motorcycle("Yamaha", "R1", 2020));
        vehicles.add(new Truck("Volvo", "FH16", 2015));

        for (Vehicle v : vehicles) {
            System.out.println("\n--------------------------");
            v.displayInfo();
            System.out.println("Type energier: " + v.getFuelType());
            v.start();
            v.accelerate();
            v.brake();


            if (v instanceof Serviceable) {
                Serviceable s = (Serviceable) v;
                if (s.needsService()) {
                    System.out.println("⚙️ This truck needs service!");
                    s.performService();
                } else {
                    System.out.println("✅ This truck is in good condition.");
                }
            }
        }
    }
}
