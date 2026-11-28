import notifications.NotificationFactory;
import notifications.EmailNotificationFactory;
import notifications.SMSNotificationFactory;
import singleton.DatabaseConnection;
import builders.Computer;
import adapter.*;
import decorator.*;
import facade.OrderFacade;
import Strategy.*;


public class Main {
    public static void main(String[] args) {

        //^ factory method
        // NotificationFactory factory;
        // factory = new EmailNotificationFactory();

        // factory.sendNotification("Welcome!");

        // factory = new SMSNotificationFactory();

        // factory.sendNotification("Your OTP is 123456");

        //^ Singleton

        // DatabaseConnection db1 = DatabaseConnection.getInstance();

        // DatabaseConnection db2 =  DatabaseConnection.getInstance();


        // db1.connect();

        // System.out.println(db1==db2);

        //^ Builder
        // Computer pc = new Computer.Builder("I7",32)
        //                     .storage(1000)
        //                     .gpu("RTX")
        //                     .operatingSystem("WIN")
        //                     .build();
        // pc.displaySpecs();

        //^ adapter
        // PaymentProcessor processor=new PayPalAdapter(new PayPal());

        // processor.pay(500);

        //^ decorator 
        // Coffee coffee = new SimpleCoffee();

        // System.out.println(coffee.getDescription());
        // System.out.println(coffee.getCost());

        // // Add milk
        // coffee = new MilkDecorator(coffee);

        // // Add caramel
        // coffee = new CaramelDecorator(coffee);

        // System.out.println(coffee.getDescription());
        // System.out.println(coffee.getCost());

        //^ Facade
        // OrderFacade order = new OrderFacade();

        // order.placeOrder("Laptop", 1200);

        //^Strategy
        ShoppingCart cart = new ShoppingCart();

        // Pay using credit card
        cart.setPaymentStrategy(
            new CreditCardStrategy()
        );

        cart.checkout(150);

        // Switch to PayPal
        cart.setPaymentStrategy(
            new PayPalStrategy()
        );

        cart.checkout(250);

        // Switch to cash
        cart.setPaymentStrategy(
            new CashStrategy()
        );

        cart.checkout(100);

        


    }
}