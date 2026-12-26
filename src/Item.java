public class Item implements Comparable<Item>{
    static  int counter = 1;
    String id;
    String name;
    double price;
    int quantity;

    public static String generateUniqueID(){
        return "UI" + counter++;
    }


    public Item(String name, double price, int quantity) {
        this.id = generateUniqueID();
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Item{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }

    @Override
    public int compareTo(Item other){
        return this.getName().compareTo(other.getName());
    }

    @Override
    public int hashCode(){
        return id.hashCode();
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Item)) return false;

        Item item = (Item) o;
        return id.equals(item.id);
    }


}
