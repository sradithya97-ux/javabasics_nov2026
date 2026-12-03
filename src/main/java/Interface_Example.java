interface payment{
    void pay(int amount);
}

class CreditCards implements payment{

    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}
class DebitCards implements payment{

    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Debit Card");
    }
}

public class Interface_Example {
    public static void main(String[] args) {
        payment p1 = new CreditCards();
        p1.pay(1000);

        payment p2 = new DebitCards();
        p2.pay(500);
    }
}
