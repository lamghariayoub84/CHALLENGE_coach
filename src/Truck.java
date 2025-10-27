import java.time.Year;

public class Truck extends Vehicle implements Serviceable {

    public Truck(String brand, String model, int year) {
        super(brand, model, year);
    }

    @Override
    public String getFuelType() {
        return "Diesel";
    }

    @Override
    public void start() {
        System.out.println("Truck is starting...");
    }

    @Override
    public void accelerate() {
        System.out.println("Truck is accelerating slowly...");
    }

    @Override
    public void brake() {
        System.out.println("Truck is braking heavily...");
    }

    @Override
    public void performService() {
        System.out.println("Truck is being serviced...");
    }

    @Override
    public boolean needsService() {
        int currentYear = Year.now().getValue();
        return currentYear - year > 5;
    }
}

