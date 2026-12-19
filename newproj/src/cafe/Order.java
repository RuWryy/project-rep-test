package cafe;

public class Order {
    private int id;
    private String name;
    private double price;
    private boolean available;
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public boolean isAvailable() {
        return available;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPrice(double price) {
        if(price >= 0){
        this.price = price;
        }
        else{
            System.out.println("Incorrect data : " + this.price);
        }
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    public Order(){
        this.id = -1;
        this.name = "noname";
        this.price = 0;
        this.available = false;
    }
    public Order(int id,String name,double price, boolean available){
        this.id = id;
        this.name = name;
        setPrice(price);
        this.available = available;
    }
    public int checkAvailability(){
        if (available){
            return this.id;
        }
        else{
            System.out.println("Not available dish");
            return -1;
        }
    }
    public void makeUnavailable(){
        this.available = false;
    }

}
