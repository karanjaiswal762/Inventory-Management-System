import java.util.*;

public class Inventory <T extends  Item>{
   private HashMap<String , T> hm;

   public Inventory(){
       hm = new HashMap<>();
   }


    public void addItem(T item){
        if(item.getQuantity() < 0){
            throw new RuntimeException("Quantity cannot be negative");
        }
        if(hm.containsKey(item.getId())){
            throw new RuntimeException("item " + item.getId() + " already exists");
        }

        hm.put(item.getId(), item);
    }

    public void removeItem(String id){

       if(!hm.containsKey(id)){
          throw new RuntimeException("Item not found with ID " + id);
       }

       hm.remove(id);
    }

    public T getItem(String id){


        if(!hm.containsKey(id)){
            throw new RuntimeException("Item not found with ID: " + id);
        }

       return hm.get(id);
    }

    public List<T> getAllItems(){
        return new ArrayList<>(hm.values());
    }

    public List<T> filterByPriceRange(double minprice , double maxprice){
       List<T> filterByPriceItem = new ArrayList<>();

       for(T item : hm.values()){

           if(item.getPrice() >=  minprice && item.getPrice() <= maxprice){
               filterByPriceItem.add(item);
           }
       }

       return filterByPriceItem;
    }

    public List<T> filterbyAvailability(){
       List<T> availableItem = new ArrayList<>();

       for(T item : hm.values()){
           if(item.getQuantity() > 0){
               availableItem.add(item);
           }
       }

       return availableItem;
    }

}
