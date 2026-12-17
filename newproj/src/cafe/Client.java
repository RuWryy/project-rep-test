package cafe;

public class Client {
    private int id;
    private String name;
    private double money;
    private boolean ordered;
    private static int counter;
    public int getId() {
        return id;
    }
    public String getName(){
        return name;
    }
    public double getMoney() {
        return money;
    }
    public boolean isOrdered(){
        return ordered;
    }
    public static int getCounter(){
        return counter;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setMoney(double money){
        if(money >= 0){
        this.money = money;
        }
        else{
            System.out.println("Incorrect data");
        }
    }
    public void setOrdered(boolean ordered){
        this.ordered = ordered;
    }
    public Client(){
        counter++;
        this.id = -1;
        this.name = "unknown";
        this.money = 0;
        this.ordered = false;
    }
    public Client(int id, String name, double money, boolean ordered){
        counter++;
        this.id = id;
        this.name = name;
        setMoney(money);
        this.ordered = ordered;
    }

    public void takeOrder(){
        if(ordered == false) {
            System.out.println("I am ordering..");
            this.ordered = true;
        }
    }
    public double pay(){
        if(money>=100){
//            later there will be exact the orders price but for now its just 100
            this.money -= 100;
            System.out.println("You paid thanks for coming!");
            this.ordered = false;
        }
        else{
            System.out.println("Not enough money go wash dishes");
        }
        return money;
    }
}
