import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
   public static void main(String[] args) {
       List<Item> items = new ArrayList<>();
       Electronics laptop = new Electronics(
               "E001", "Laptop", 75000.0, 10, 2);
       Electronics phone = new Electronics(
               "E002", "Phone", 30000.0, 5, 2);

       Clothing shirt = new Clothing(
               "C001", "T-Shirt", 999.0, 20, "M");
       Clothing jeans = new Clothing(
               "C002", "Jeans", 1999.0, 10, "L");
       Book javaBook = new Book(
               "B001", "Java Programming", 599.0, 25, "James Gosling");
       Book novel = new Book(
               "B002", "The Alchemist", 399.0, 30, "Paulo Coelho");
       items.add(laptop);
       items.add(phone);
       items.add(shirt);
       items.add(jeans);
       items.add(javaBook);
       items.add(novel);

       // Display items before sorting
       System.out.println("Items before sorting:");
       for (Item item : items) {
           System.out.println(item.getName());
       }

       // Sort items alphabetically by name
       Collections.sort(items);

       // Display items after sorting
       System.out.println("\nItems after sorting by name:");
       for (Item item : items) {
           System.out.println(
                   "ID: " + item.getId()
                           + ", Name: " + item.getName()
                           + ", Price: " + item.getPrice()
                           + ", Quantity: " + item.getQuantity()
           );
       }


   }
}