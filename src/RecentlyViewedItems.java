
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class RecentlyViewedItems<Item> {
    private LinkedList<Item> list;
    private Integer Maxsize = 10;

    public RecentlyViewedItems(){
        list = new LinkedList<>();
    }

    public void addRecentlyViewedItem(Item item){
        if(item == null){
            throw new RuntimeException("Item is not present");
        }
        list.remove(item);

        list.addFirst(item);

        if(list.size() > Maxsize){
            list.removeLast();
        }
    }

    public List<Item> getRecentlyViewedItem(){
        return new ArrayList<>(list);
    }


}
