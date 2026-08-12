import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class RecentlyViewedItems {
    private LinkedList<Item> items;
    private int MAX_SIZE = 10;

    public RecentlyViewedItems() {
        items = new LinkedList<>();
    }

    public void addRecentlyViewedItem(Item item){
        items.remove(item);
        items.addFirst(item);
        if(items.size() > MAX_SIZE){
            items.removeLast();
        }
    }

    public List<Item> getRecentlyViewedItem(){
        return new ArrayList<>(items);
    }
}