import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Client {
    public static void main(String[] args) {
        List<Item> items = new ArrayList<>();
        Item i1 = new Item("Shirt", 2009.99, 10);
        Item i2 = new Item("Jeans", 1011.00, 20);
        Item i3 = new Item("Cap", 210.99, 200);
        Item i4 = new Item("Book", 199.00, 10);

        items.add(i1);
        items.add(i2);
        items.add(i3);
        items.add(i4);

        Collections.sort(items);
        System.out.println(items);

        Inventory<Item> ItemInventory = new Inventory<>();

        ItemInventory.addItem(i1);
        ItemInventory.addItem(i2);
        ItemInventory.addItem(i3);
        ItemInventory.addItem(i4);

        List<Item> result = ItemInventory.filterByPriceRange(200.00 , 1600.00);
        System.out.println("Item within price range");

        for(Item a : result){
            System.out.println(a);
        }

        List<Item> availabeitem = ItemInventory.filterbyAvailability();

        System.out.println("Available items : ");

        for(Item item : availabeitem){
            System.out.println(item);
        }



//        List<Item> items2 = new ArrayList<>();
//        Item C1 = new Item("Shirt", 2009.99, 10);
//        Item C2 = new Item("Jeans", 1011.00, 20);
//        Item C3 = new Item("Cap", 210.99, 200);
//        Item C4 = new Item("Book", 199.00, 10);
//
//        items2.add(C1);
//        items2.add(C2);
//        items2.add(C3);
//        items2.add(C4);
//
//
//        Collections.sort(items2 , new ItemPriceComparator());
//        System.out.println(items2);



    }
}
