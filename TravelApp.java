import java.util.ArrayList;
import java.util.List;

interface GenericStorage<T> {
    void addItem(T item);
    T getItem(int index);
    boolean searchItem(T item);
}

class StorageList<T> implements GenericStorage<T> {
    private List<T> items = new ArrayList<>();

    @Override
    public void addItem(T item) {
        items.add(item);
    }

    @Override
    public T getItem(int index) {
        if (index < 0 || index >= items.size()) {
            throw new IndexOutOfBoundsException("Invalid index!");
        }
        return items.get(index);
    }

    @Override
    public boolean searchItem(T item) {
        return items.contains(item);
    }

    public List<T> getAll() {
        return items;
    }
}

class DisplayUtils {
    public static <T> void displayList(List<T> list) {
        System.out.println("Displaying List:");
        for (T element : list) {
            System.out.println(" - " + element);
        }
        System.out.println();
    }
}

class Destination {
    private String name;
    private String country;
    private double price;

    public Destination(String name, String country, double price) {
        this.name = name;
        this.country = country;
        this.price = price;
    }

    @Override
    public String toString() {
        return name + " (" + country + ") - ₹" + price;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Destination)) return false;
        Destination other = (Destination) obj;

        return name.equals(other.name) && country.equals(other.country);
    }
}

public class TravelApp {
    public static void main(String[] args) {

        StorageList<Destination> travelDestinations = new StorageList<>();

        Destination d1 = new Destination("Goa Beach", "India", 6000);
        Destination d2 = new Destination("Bali", "Indonesia", 25000);
        Destination d3 = new Destination("Paris", "France", 55000);

        // Adding items
        travelDestinations.addItem(d1);
        travelDestinations.addItem(d2);
        travelDestinations.addItem(d3);

        System.out.println("Retrieved: " + travelDestinations.getItem(1));
        System.out.println("Search Paris: " + travelDestinations.searchItem(d3));
        System.out.println();

        DisplayUtils.displayList(travelDestinations.getAll());


        // String list
        List<String> cities = List.of("Mumbai", "Tokyo", "New York");
        DisplayUtils.displayList(cities);

        // Integer list
        List<Integer> ratings = List.of(5, 4, 3, 5);
        DisplayUtils.displayList(ratings);

        // Object list
        List<Object> mixed = List.of("Flight", 103, 99.9);
        DisplayUtils.displayList(mixed);
    }
}
