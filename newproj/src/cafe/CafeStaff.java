package cafe;

public class CafeStaff {
    private int id;
    private String name;
    private String position;
    private boolean working;
    private double tips;
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getPosition() {
        return position;
    }
    public boolean isWorking() {
        return working;
    }
    public double getTips() {
        return tips;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPosition(String position) {
        this.position = position;
    }
    public void setTips(double tips) {
        if(tips >= 0){
        this.tips = tips;}
    }
    public void setWorking(boolean working) {
        this.working = working;
    }

    public CafeStaff(){
        this.id = -1;
        this.name= "unknown";
        this.position = "unknown";
        this.tips = 0;
        this.working = false;
    }
    public CafeStaff(int id,String name, String position,double tips,boolean working){
        this.id = id;
        this.name= name;
        this.position = position;
        setTips(tips);
        this.working = working;
    }
    public void takeABreak(){
        if(working){
            working = false;
        }
    }
    public double serve(double orderPrice){
        if(working){
            System.out.println("Thanks for coming to our restaurant");
            this.tips += orderPrice * 0.1;
        }
        return tips;
    }
}
