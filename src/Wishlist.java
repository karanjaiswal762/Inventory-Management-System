import java.util.HashSet;

public class Wishlist {

    private HashSet<Item> hs;

    public Wishlist(){
        hs = new HashSet<>();
    }

    public void addToWishlist(Item item){
        if(item == null){
            throw new RuntimeException();
        }

        hs.add(item);
    }

    public boolean removeFromWishlist (Item item){
        if(item == null){
            throw  new RuntimeException();
        }

        return hs.remove(item);
    }

    public HashSet<Item> getWishlist() {
        return hs;
    }
}
