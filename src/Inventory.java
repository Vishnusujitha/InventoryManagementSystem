import java.util.*;

public class Inventory <T extends Item> {
    private HashMap<String, T> items;

    public Inventory() {
        items = new HashMap<>();
    }

    public void addItem(T item) throws InvalidQuantityException, DuplicateItemException {
        if (item.getQuantity() < 0) {
            throw new InvalidQuantityException("Quantity Cannot be negative");
        }
        if (items.containsKey(item.getId())) {
            throw new DuplicateItemException("Item " + item.getId() + " already exists");
        }
        items.put(item.getId(), item);
    }

    public void remove(String id) {
        items.remove(id);
    }

    public T getItem(String id) {
        return items.get(id);
    }

    public Collection<T> getAllItems() {
        return items.values();
    }

    public List<T> filterByPriceRange(double minPrice, double maxPrice) {
        List<T> filtered = new ArrayList<>();
        for (T item : items.values()) {
            if (item.getPrice() >= minPrice && item.getPrice() <= maxPrice) {
                filtered.add(item);
            }
        }
        return filtered;
    }

    public List<T> filterByAvailability() {
        List<T> filtered = new ArrayList<>();
        for (T item : items.values()) {
            if (item.getQuantity() > 0) {
                filtered.add(item);
            }
        }
        return filtered;
    }

    public List<T> sortedItems(Comparator<T> comparator){
        List<T> sortedItems = new ArrayList<>(items.values());
        Collections.sort(sortedItems, comparator);
        return sortedItems;
    }
}