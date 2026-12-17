package cafe;

public class Order {
    private int id;
    private String name;
    private double price;
    private boolean availible;
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public boolean isAvailible() {
        return availible;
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
            System.out.println("Incorrect data");
        }
    }
    public void setAvailible(boolean availible) {
        this.availible = availible;
    }
    public Order(){
        id = -1;
        name = "noname";
        price = 0;
        availible = false;
    }
    public Order(int id,String name,double price, boolean availible){
        this.id = id;
        this.name = name;
        setPrice(price);
        this.availible = availible;
    }
    public int availibility(){
        if (availible){
            return this.id;
        }
        else{
            System.out.println("Not availible dish");
            return -1;
        }
    }
    public void unavailible(){
        this.availible = false;
    }

}
