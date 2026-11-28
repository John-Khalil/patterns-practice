package Strategy;


public class CashStrategy implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println(
            "Paid $" + amount + " using Cash"
        );
    }
}

