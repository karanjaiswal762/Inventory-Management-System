public class Order implements Comparable<Order> {

    private  String OrederId;
    private  boolean isexpress;

    public Order(String orederId, boolean isexpress) {
        OrederId = orederId;
        this.isexpress = isexpress;
    }

    public String getOrederId() {
        return OrederId;
    }

    public void setOrederId(String orederId) {
        OrederId = orederId;
    }

    public boolean isIsexpress() {
        return isexpress;
    }

    public void setIsexpress(boolean isexpress) {
        this.isexpress = isexpress;
    }


    @Override
    public int compareTo(Order o) {
        if(this.isexpress && o.isexpress){
            return this.OrederId.compareTo(o.OrederId);
        }
        else if(this.isexpress){
            return -1;
        }

        return +1;

    }
}
