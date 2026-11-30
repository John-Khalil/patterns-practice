import notifications.NotificationFactory;
import notifications.EmailNotificationFactory;
import notifications.SMSNotificationFactory;
import singleton.DatabaseConnection;
import builders.Computer;
import adapter.*;
import decorator.*;
import facade.OrderFacade;
import Observer.Subscriber;
import Observer.YouTubeChannel;
import Strategy.*;
import Observer.*;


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
        // ShoppingCart cart = new ShoppingCart();

        // // Pay using credit card
        // cart.setPaymentStrategy(
        //     new CreditCardStrategy()
        // );

        // cart.checkout(150);

        // // Switch to PayPal
        // cart.setPaymentStrategy(
        //     new PayPalStrategy()
        // );

        // cart.checkout(250);

        // // Switch to cash
        // cart.setPaymentStrategy(
        //     new CashStrategy()
        // );

        // cart.checkout(100);
        
        //^ Observer
        // YouTubeChannel channel = new YouTubeChannel();

        // Observer john = new Subscriber("John");
        // Observer sarah = new Subscriber("Sarah");
        // Observer mike = new Subscriber("Mike");

        // // Subscribe
        // channel.subscribe(john);
        // channel.subscribe(sarah);
        // channel.subscribe(mike);

        // // Upload a video
        // channel.uploadVideo("Observer Pattern in Java");

        // System.out.println("----------------");

        // // Unsubscribe Sarah
        // channel.unsubscribe(sarah);

        // // Upload another video
        // channel.uploadVideo("Strategy Pattern in Java");

        int arr[]={1,2,3};
        
        


    }
}