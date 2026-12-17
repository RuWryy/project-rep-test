public class Main {

    public static void main(String[] args) {
        OfficeWorker Daniyar = new OfficeWorker();
        Daniyar.age = 40;
        Daniyar.name = "Daniyar";
        Daniyar.position = "General CEO";
        System.out.println(Daniyar.name);
        System.out.println(Daniyar.age);
        System.out.println(Daniyar.position);

        OfficeWorker Beka = new OfficeWorker("Beka" , 32);
        System.out.println(Beka.name);
        System.out.println(Beka.age);
        System.out.println(Beka.position);
        Beka.toDrinkCofee();

        OfficeWorker Talgat = new OfficeWorker("Talgat");
        System.out.println(Talgat.name);
        System.out.println(Talgat.age);
        System.out.println(Talgat.position);
        Talgat.toDrinkCofee();
        OfficeWorker someone = new OfficeWorker();
        System.out.println(someone.name);
        System.out.println(someone.age);
        System.out.println(someone.position);
        someone.toDrinkCofee();
    }
}