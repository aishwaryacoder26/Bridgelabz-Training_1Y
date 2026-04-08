class Device implements Runnable {
    private String deviceName;
    private int interval;

    public Device(String deviceName, int interval) {
        this.deviceName = deviceName;
        this.interval = interval;
    }

    @Override
    public void run() {
        int priority = Thread.currentThread().getPriority();

        for (int i = 1; i <= 5; i++) {
            long time = System.currentTimeMillis();

            System.out.println(
                    deviceName + " | Cycle: " + i +
                            " | Priority: " + priority +
                            " | Time: " + time
            );

            try {
                Thread.sleep(interval * 1000L);
            } catch (InterruptedException e) {
                System.out.println(deviceName + " interrupted");
            }
        }

        System.out.println(deviceName + " completed all cycles.");
    }
}

public class SmartHomeSystem {
    public static void main(String[] args) {

        Device temperature = new Device("Temperature Sensor", 5);
        Device security = new Device("Security Camera", 3);
        Device light = new Device("Light Controller", 4);
        Device door = new Device("Door Lock Monitor", 6);

        Thread t1 = new Thread(temperature);
        Thread t2 = new Thread(security);
        Thread t3 = new Thread(light);
        Thread t4 = new Thread(door);

        t2.setPriority(Thread.MAX_PRIORITY);
        t1.setPriority(7);
        t3.setPriority(Thread.NORM_PRIORITY);
        t4.setPriority(Thread.NORM_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }

        System.out.println("All smart home devices have completed execution.");
    }
}