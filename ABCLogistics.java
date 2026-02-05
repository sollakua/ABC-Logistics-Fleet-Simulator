import java.util.*;

// =====================================================================
// 1. TRUCK MODEL
// =====================================================================
class Truck {
    int id;
    String type;
    double fuel;         // Gasoline in Liters
    double maxFuel;
    double capacity;     // Max load in tons
    int x = 0, y = 0;    // Starting coordinates

    public Truck(int id, String type, double capacity, double maxFuel) {
        this.id = id;
        this.type = type;
        this.capacity = capacity;
        this.maxFuel = maxFuel;
        this.fuel = maxFuel;
    }

    public void deliver(int nextX, int nextY, double currentLoad) {
        // Calculate Euclidean Distance
        double distance = Math.sqrt(Math.pow(nextX - this.x, 2) + Math.pow(nextY - this.y, 2));
        
        // Consumption Formula: Base rate (0.15L/km) + Load penalty
        double consumption = distance * (0.15 + (currentLoad * 0.05));
        
        this.fuel -= consumption;
        this.x = nextX;
        this.y = nextY;

        System.out.printf("[TRUCK %d]: Target(%d,%d) | Load: %.1f t | Fuel: %.2f L %n", 
                          id, x, y, currentLoad, fuel);
    }
}

// =====================================================================
// 2. SIMULATION ENGINE
// =====================================================================
public class ABCLogistics {
    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("   ABC LOGISTICS - FLEET MANAGEMENT SYSTEM v1.0");
        System.out.println("====================================================");

        // Fleet Setup (ID, Type, Capacity, Max Tank)
        List<Truck> fleet = new ArrayList<>();
        fleet.add(new Truck(101, "Light Duty", 2.5, 50.0));
        fleet.add(new Truck(202, "Medium Duty", 8.0, 80.0));
        fleet.add(new Truck(303, "Heavy Duty", 20.0, 150.0));

        Random rand = new Random();

        // Run 5 Simulation Steps
        for (int step = 1; step <= 5; step++) {
            System.out.println("\n>>> SIMULATION STEP #" + step);
            
            for (Truck truck : fleet) {
                // Policy 1: Refill if gasoline is below 10 liters
                if (truck.fuel < 10.0) {
                    System.out.println("[!] REFILL ALERT: Truck " + truck.id + " returning to Base...");
                    truck.fuel = truck.maxFuel;
                    truck.x = 0; truck.y = 0;
                } else {
                    int targetX = rand.nextInt(50);
                    int targetY = rand.nextInt(50);
                    double load = 0.5 + (truck.capacity - 0.5) * rand.nextDouble();
                    truck.deliver(targetX, targetY, load);
                }
            }
        }

        // FINAL ANALYTICS REPORT
        System.out.println("\n" + "=".repeat(52));
        System.out.println("             FINAL FUEL ANALYTICS REPORT");
        System.out.println("=".repeat(52));
        System.out.printf("%-10s %-15s %-12s %-10s%n", "Truck ID", "Vehicle Type", "Fuel (L)", "Status");
        System.out.println("-".repeat(52));

        for (Truck t : fleet) {
            String status = (t.fuel > 20) ? "OPTIMAL" : "LOW FUEL";
            System.out.printf("%-10d %-15s %-12.2f %-10s%n", t.id, t.type, t.fuel, status);
        }
    }
}