class BankAccount implements Runnable {
    private String holderName;
    private String accountType;

    public BankAccount(String holderName, String accountType) {
        this.holderName = holderName;
        this.accountType = accountType;
    }

    @Override
    public void run() {
        int priority = Thread.currentThread().getPriority();

        for (int i = 1; i <= 3; i++) {
            System.out.println(holderName + " (" + accountType +
                    ") is checking balance. Priority: " + priority);

            try {
                Thread.sleep(2000); // simulate delay
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }
}
