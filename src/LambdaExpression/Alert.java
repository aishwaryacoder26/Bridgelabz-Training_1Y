package LambdaExpression;

public class Alert {
    String message;
    String type;
    int priority;

    public Alert(String message, String type, int priority) {
        this.message = message;
        this.type = type;
        this.priority = priority;
    }

    public void display() {
        System.out.println("[" + type + "] " + message + " (Priority: " + priority + ")");
    }
}