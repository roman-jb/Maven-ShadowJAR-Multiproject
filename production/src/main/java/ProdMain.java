import stable.prod.*;

public class ProdMain {
    public static void main(String[] args) {
        System.out.println("Production Module says hello!");
        System.out.println(">>> " + new MyLib().getHello());
        System.out.println(">>> " + new MyLib().sum(1,2));
        System.out.println(">>> " + new Extra().isItTrue(true));
        System.out.println(">>> " + new Extra().myRandomNumber());
    }
}
