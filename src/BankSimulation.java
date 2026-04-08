public class BankSimulation {
    public static void main(String[] args) {

        BankAccount premiumUser = new BankAccount("Aman", "Premium");
        BankAccount regularUser = new BankAccount("Riya", "Regular");
        BankAccount basicUser = new BankAccount("Karan", "Basic");

        Thread t1 = new Thread(premiumUser);
        Thread t2 = new Thread(regularUser);
        Thread t3 = new Thread(basicUser);

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MIN_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
    }
}