import cafe.CafeStaff;
import cafe.Client;
import cafe.Order;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//        Clients class creaig through empty and parametrized constructors;
        Client nurzhan = new Client(1, "nurzhan", 100.0, false);
        Client zheka = new Client();
//        Cafe Staff class
        CafeStaff jamal = new CafeStaff(1,"jamal","Head - waiter", 0, true);
        CafeStaff hyro = new CafeStaff();
//        Order class
        Order pizza = new Order(1,"pizza", 75.0,true);
        Order coffee = new Order();


//        showing their conditions:
        System.out.println("My name is "+ nurzhan.getName()+ " i am excited to take my first order and i come up with " + nurzhan.getMoney());
        System.out.println("My name is "+ zheka.getName()+ " i am excited to take my first order and i come up with " + zheka.getMoney());

//        setting with scanner
        System.out.println("Enter name: ");
        zheka.setName(scanner.nextLine());
        System.out.println("Enter money: ");
        zheka.setMoney(scanner.nextDouble());
        System.out.println("Now " + zheka.getName() + " has " + zheka.getMoney());
        zheka.setMoney(-5);//setting wrong value to check what it returns
        System.out.println("Money after wrong value: " + zheka.getMoney());


        System.out.println("hyro before: " + hyro.getName() + ", " + hyro.getPosition() + ", works: " + hyro.isWorking());
        hyro.setName("Hyro");
        hyro.setPosition("Barista");
        hyro.setWorking(true);
        System.out.println("hyro after: " + hyro.getName() + ", " + hyro.getPosition() + ", works: " + hyro.isWorking());



        System.out.println("coffee before: " + coffee.getName() + ", " + coffee.getPrice() + ", available: " + coffee.isAvailable());
        coffee.setName("coffee");
        coffee.setPrice(30);
        coffee.setAvailable(true);
        System.out.println("coffee after: " + coffee.getName() + ", " + coffee.getPrice() + ", available: " + coffee.isAvailable());
        coffee.setPrice(-5);//also showing that you cant put wrong values like coffee cant have negative price


//        methods
        nurzhan.takeOrder();
        System.out.println("Money left: " + nurzhan.pay(pizza.getPrice()));
        System.out.println("Jamal tips: " + jamal.serve(100));
        jamal.takeABreak();
        System.out.println("Jamal works: " + jamal.isWorking());
        System.out.println("Pizza id: " + pizza.checkAvailability());//if available then returns id
        pizza.makeUnavailable();//making unavailable to check condition after
        System.out.println("Pizza available: " + pizza.isAvailable());

//        massive
        Client[] users = new Client[3];
        for(int i = 0;i< users.length;i++){
            users[i] = new Client(i, "Client"+i, 100,false);
        }
        for(int i = 0;i< users.length;i++){
            System.out.println(users[i].getId() + " | " + users[i].getName() + " | money: " + users[i].getMoney() + " | ordered: " + users[i].isOrdered());
        }
        System.out.println("Clients total: " + Client.getCounter());
    }
}