import java.util.*;

class Location {
    double x;
    double y;

    Location(double x, double y) {
        this.x = x;
        this.y = y;
    }

    double distance(Location other) {
        return Math.sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2));
    }
}

class User {
    String name;
    String phone;

    User(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}

class Driver extends User {
    String vehicle;
    boolean available;
    Location location;

    Driver(String name, String phone, String vehicle, Location location) {
        super(name, phone);
        this.vehicle = vehicle;
        this.location = location;
        this.available = true;
    }
}

class Ride {
    User user;
    Driver driver;
    Location pickup;
    Location drop;
    double fare;

    Ride(User user, Driver driver, Location pickup, Location drop, double fare) {
        this.user = user;
        this.driver = driver;
        this.pickup = pickup;
        this.drop = drop;
        this.fare = fare;
    }
}

class DriverService {
    List<Driver> drivers = new ArrayList<>();

    void addDriver(Driver d) {
        drivers.add(d);
    }

    Driver findNearest(Location pickup) {
        Driver best = null;
        double min = Double.MAX_VALUE;

        for (Driver d : drivers) {
            if (d.available) {
                double dist = d.location.distance(pickup);
                if (dist < min) {
                    min = dist;
                    best = d;
                }
            }
        }
        return best;
    }
}

class PricingService {
    double calculate(Location a, Location b) {
        return a.distance(b) * 10;
    }
}

class RideService {
    DriverService driverService = new DriverService();
    PricingService pricingService = new PricingService();

    Ride book(User user, Location pickup, Location drop) {
        Driver d = driverService.findNearest(pickup);
        if (d == null) return null;
        d.available = false;
        double fare = pricingService.calculate(pickup, drop);
        return new Ride(user, d, pickup, drop, fare);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RideService rideService = new RideService();

        while (true) {
            System.out.println("\n1. Add Driver");
            System.out.println("2. Book Ride");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Driver name: ");
                String name = sc.next();
                System.out.print("Phone: ");
                String phone = sc.next();
                System.out.print("Vehicle: ");
                String vehicle = sc.next();
                System.out.print("Location x y: ");
                double x = sc.nextDouble();
                double y = sc.nextDouble();

                Driver d = new Driver(name, phone, vehicle, new Location(x, y));
                rideService.driverService.addDriver(d);

                System.out.println("Driver added");

            } else if (choice == 2) {
                System.out.print("User name: ");
                String uname = sc.next();
                System.out.print("Phone: ");
                String uphone = sc.next();

                User user = new User(uname, uphone);

                System.out.print("Pickup x y: ");
                double px = sc.nextDouble();
                double py = sc.nextDouble();

                System.out.print("Drop x y: ");
                double dx = sc.nextDouble();
                double dy = sc.nextDouble();

                Ride ride = rideService.book(user, new Location(px, py), new Location(dx, dy));

                if (ride == null) {
                    System.out.println("No drivers available");
                } else {
                    System.out.println("Driver: " + ride.driver.name);
                    System.out.println("Vehicle: " + ride.driver.vehicle);
                    System.out.println("Fare: " + Math.round(ride.fare));
                }

            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
    }
}
//Output:
// 1. Add Driver
// 2. Book Ride
// 3. Exit
