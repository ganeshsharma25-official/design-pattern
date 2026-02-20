public class App {
    public static void main(String[] args) throws Exception {
        // System.out.println("Hello, World!");

        Coffee myOrder = new SimpleCoffee();

        myOrder = new MilkDecorator(myOrder);

        myOrder = new SugarDecorator(myOrder);

        System.out.println("COST: " + myOrder.getCost() + ", " + "ORDER: " + myOrder.getDescription());
    }
}
