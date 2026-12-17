public class OfficeWorker {
    public String name;
    public int age;
    public String position;
    public OfficeWorker(){
        this.name = "unknown";
    }
    public OfficeWorker(String name, int age, String position){
        this.name = name;
        this.age= age;
        this.position = "Intern";
    }
    public OfficeWorker(String name, int age){
        this.name = name;
        this.age= age;
        this.position = "Intern";
    }
    public OfficeWorker(String name){
        this.name = name;
        this.age= 18;
        this.position = "Intern";
    }
    public void toDrinkCofee(){
        System.out.println(name +" says : Ugh work is hard today..");
    }
}
