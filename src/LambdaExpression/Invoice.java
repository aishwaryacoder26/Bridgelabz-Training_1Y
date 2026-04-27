package LambdaExpression;

public class Invoice {
    String transactionId;

    public Invoice(String transactionId) {
        this.transactionId = transactionId;
    }

    public void display() {
        System.out.println("Invoice created for Transaction ID: " + transactionId);
    }
}