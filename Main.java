package lab6;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.*;

public class Main {

    public static void main(String[] args) {
        // 1. Створення списку рейсів
        ArrayList<Flight> flights = new ArrayList<>();
        flights.add(new Flight(1, "Kyiv", 750));
        flights.add(new Flight(2, "Warsaw", 450));
        flights.add(new Flight(3, "London", 2400));
        flights.add(new Flight(4, "Odessa", 480));

        System.out.println("1. INITIAL LIST");
        flights.forEach(System.out::println); // method reference

        System.out.println("\n2. CUSTOM INTERFACE (ANONYMOUS CLASS)");
        Printer<Flight> printerAnon = new Printer<Flight>() {
            @Override
            public void print(Flight f) {
                System.out.println("Anonymous print -> " + f.getCity());
            }
        };
        flights.forEach(printerAnon::print);

        System.out.println("\n3. CUSTOM INTERFACE (LAMBDA)");
        Printer<Flight> printerLambda =
                f -> System.out.println("Lambda print -> " + f.getCity());
        flights.forEach(printerLambda::print);

        System.out.println("\n4. SORT BY DISTANCE");
        flights.sort(Comparator.comparingInt(Flight::getDistance));
        flights.forEach(System.out::println);

        System.out.println("\n5. FILTER (distance >= 500)");
        Predicate<Flight> longFlight = f -> f.getDistance() >= 500;
        ArrayList<Flight> filtered = new ArrayList<>(flights);
        filtered.removeIf(f -> !longFlight.test(f));
        filtered.forEach(System.out::println);

        System.out.println("\n6. FUNCTIONAL INTERFACES DEMO");

        Function<Flight, Integer> getDistance = Flight::getDistance;
        filtered.forEach(f ->
                System.out.println(f.getCity() + " -> " + getDistance.apply(f) + " km"));

        Consumer<Flight> cityPrinter = f -> System.out.println("City: " + f.getCity());
        System.out.println("\nConsumer demo:");
        filtered.forEach(cityPrinter);

        Supplier<Flight> defaultFlight = () -> new Flight(0, "DefaultCity", 100);
        System.out.println("\nSupplier demo:");
        System.out.println(defaultFlight.get());

        System.out.println("\n7. METHOD REFERENCE");
        filtered.forEach(System.out::println);

    }
}
