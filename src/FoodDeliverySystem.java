class Order implements Runnable {
    private int orderId;
    private String restaurant;
    private int deliveryTime;

    public Order(int orderId, String restaurant, int deliveryTime) {
        this.orderId = orderId;
        this.restaurant = restaurant;
        this.deliveryTime = deliveryTime;
    }

    @Override
    public void run() {
        String agent = Thread.currentThread().getName();
        int priority = Thread.currentThread().getPriority();

        long startTime = System.currentTimeMillis();

        System.out.println(agent + " started Order " + orderId +
                " | Restaurant: " + restaurant +
                " | Priority: " + priority +
                " | Status: Picked Up");

        try {
            Thread.sleep(1000);

            System.out.println(agent + " | Order " + orderId + " | In Transit");

            Thread.sleep(deliveryTime * 1000L);

            System.out.println(agent + " | Order " + orderId + " | Delivered");

        } catch (InterruptedException e) {
            System.out.println("Order interrupted");
        }

        long endTime = System.currentTimeMillis();
        long totalTime = (endTime - startTime) / 1000;

        System.out.println("Order " + orderId + " completed in " + totalTime + " seconds\n");
    }
}

public class FoodDeliverySystem {
    public static void main(String[] args) {

        Order o1 = new Order(101, "McDonalds", 3);
        Order o2 = new Order(102, "Dominos", 5);
        Order o3 = new Order(103, "KFC", 4);
        Order o4 = new Order(104, "Burger King", 2);
        Order o5 = new Order(105, "Subway", 6);

        Thread t1 = new Thread(o1, "Agent-1");
        Thread t2 = new Thread(o2, "Agent-2");
        Thread t3 = new Thread(o3, "Agent-3");
        Thread t4 = new Thread(o4, "Agent-4");
        Thread t5 = new Thread(o5, "Agent-5");

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(5);
        t3.setPriority(3);
        t4.setPriority(Thread.MAX_PRIORITY);
        t5.setPriority(5);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }
}