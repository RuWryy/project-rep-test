package cafe;

public class CafeStaff {
    private int id;
    private String name;
    private String position;
    private boolean works;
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
    public boolean isWorks() {
        return works;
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
    public void setWorks(boolean works) {
        this.works = works;
    }

    public CafeStaff(){
        this.id = -1;
        this.name= "unknown";
        this.position = "unknown";
        this.tips = 0;
        this.works = false;
    }
    public CafeStaff(int id,String name, String position,double tips,boolean works){
        this.id = id;
        this.name= name;
        this.position = position;
        setTips(tips);
        this.works = works;
    }
    public void takeaBreak(){
        if(works){
            works = false;
        }
    }
    public double serve(double order){
        if(works){
            System.out.println("hey what you want to eat?");
            this.tips += order * 0.1;
        }
        return tips;
    }
}
