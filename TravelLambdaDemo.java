import java.util.*;
import java.util.stream.*;

class Destination {
    private String name;
    private String country;
    private double price;

    public Destination(String name, String country, double price) {
        this.name = name;
        this.country = country;
        this.price = price;
    }

    public String getName() { return name; }
    public String getCountry() { return country; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Destination{name='" + name + "', country='" + country + "', price=" + price + "}";
    }
}

@FunctionalInterface
interface Greeter {
    void greet();
}

@FunctionalInterface
interface CityPrinter {
    void print(String city);
}

@FunctionalInterface
interface CostCalculator {
    double calculate(double a, double b);
}

public class TravelLambdaDemo {

    public static void main(String[] args) {

        System.out.println("=== 1. Lambda Expressions ===\n");

        Greeter welcome = () -> System.out.println("Welcome to the Travel App!");
        welcome.greet();

        CityPrinter printer = (city) -> System.out.println("Selected City: " + city);
        printer.print("Tokyo");

        CostCalculator addCost = (a, b) -> a + b;
        System.out.println("\nTotal Cost (Flight + Hotel): " + addCost.calculate(30000, 15000));

        CostCalculator detailedCalc = (a, b) -> {
            System.out.println("\nCalculating total trip cost...");
            return a + b;
        };
        System.out.println("Final Total: " + detailedCalc.calculate(20000, 12000));



        System.out.println("\n\n=== 2. Java Streams ===\n");

        List<Destination> destinations = Arrays.asList(
            new Destination("Goa Beach", "India", 6000),
            new Destination("Bali", "Indonesia", 25000),
            new Destination("Paris", "France", 55000),
            new Destination("Kuala Lumpur", "Malaysia", 20000),
            new Destination("Tokyo", "Japan", 45000)
        );

        System.out.println("2.1 Filtering (Price > 20000):");
        destinations.stream()
            .filter(d -> d.getPrice() > 20000)
            .forEach(System.out::println);

        System.out.println("\n2.2 Mapping (Only Names):");
        destinations.stream()
            .map(Destination::getName)
            .forEach(name -> System.out.println("- " + name));

        System.out.println("\n2.3 Sorting by Price (Ascending):");
        destinations.stream()
            .sorted(Comparator.comparingDouble(Destination::getPrice))
            .forEach(System.out::println);

        System.out.println("\n2.4 Reducing (Total cost of all destinations):");
        double totalCost = destinations.stream()
            .map(Destination::getPrice)
            .reduce(0.0, (sum, price) -> sum + price);
        System.out.println("Total Price: ₹" + totalCost);

        System.out.println("\n2.5 Collecting:");

        System.out.println("\nCollect Names to List:");
        List<String> names = destinations.stream()
            .map(Destination::getName)
            .collect(Collectors.toList());
        System.out.println(names);

        System.out.println("\nCollect Countries to Set:");
        Set<String> countries = destinations.stream()
            .map(Destination::getCountry)
            .collect(Collectors.toSet());
        System.out.println(countries);

        System.out.println("\nCollect to Map (Name -> Price):");
        Map<String, Double> map = destinations.stream()
            .collect(Collectors.toMap(Destination::getName, Destination::getPrice));
        map.forEach((n, p) -> System.out.println(n + " => ₹" + p));
    }
}




