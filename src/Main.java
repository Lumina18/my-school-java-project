import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            System.out.println("Enter Car Make:");
            String make = scanner.nextLine();

            System.out.println("Enter Car Model:");
            String model = scanner.nextLine();

            System.out.println("Enter Car Year:");
            int year = scanner.nextInt();

            Car car = new Car(make, model, year);

            System.out.println("Enter Number of Doors:");
            int doors = scanner.nextInt();
            scanner.nextLine();

            car.setNumberOfDoors(doors);

            System.out.println("Enter Fuel Type:");
            String fuel = scanner.nextLine();
            car.setFuelType(fuel);

            System.out.println("\nCar Information:");
            System.out.println(car.getMake() + " " + car.getModel());
            System.out.println("Year: " + car.getYear());
            System.out.println("Doors: " + car.getNumberOfDoors());
            System.out.println("Fuel: " + car.getFuelType());

        }

        catch (Exception e) {
            System.out.println("Invalid input!");
        }

        scanner.close();
    }
}