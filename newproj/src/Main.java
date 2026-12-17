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

//        setting name with scanner
        System.out.println("Enter name: ");
        zheka.setName(scanner.nextLine());
        System.out.println(zheka.getName());

//        methods
        nurzhan.takeOrder();
        System.out.println(nurzhan.pay());

        System.out.println(jamal.serve(100));
        jamal.takeaBreak();

        System.out.println(pizza.availibility());
        pizza.unavailible();

//        massive
        Client[] users = new Client[3];
        for(int i = 0;i< users.length;i++){
            users[i] = new Client(i, "Client"+i, 100,false);
        }
        for(int i = 0;i< users.length;i++){
            System.out.println(users[i].getName());
            System.out.println(users[i].getId());
            System.out.println(users[i].getMoney());
            System.out.println(users[i].isOrdered());
        }
        System.out.println(Client.getCounter()); 
    }
}