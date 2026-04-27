package LambdaExpression;

import java.util.*;
import java.util.function.Predicate;

public class NotificationFiltering {

    public static void main(String[] args) {

        List<Alert> alerts = new ArrayList<>();

        alerts.add(new Alert("Patient heart rate critical!", "Critical", 10));
        alerts.add(new Alert("Medicine time reminder", "Reminder", 5));
        alerts.add(new Alert("Routine checkup scheduled", "General", 3));
        alerts.add(new Alert("Emergency in ICU!", "Critical", 9));

        System.out.println("All Alerts:");
        display(alerts);

        Predicate<Alert> criticalFilter = a -> a.type.equals("Critical");

        System.out.println("\nOnly Critical Alerts:");
        filterAlerts(alerts, criticalFilter);

        Predicate<Alert> highPriorityFilter = a -> a.priority >= 8;

        System.out.println("\nHigh Priority Alerts:");
        filterAlerts(alerts, highPriorityFilter);

        System.out.println("\nCritical AND High Priority Alerts:");
        filterAlerts(alerts, criticalFilter.and(highPriorityFilter));
    }

    public static void filterAlerts(List<Alert> alerts, Predicate<Alert> condition) {
        for (Alert a : alerts) {
            if (condition.test(a)) {
                a.display();
            }
        }
    }

    public static void display(List<Alert> alerts) {
        for (Alert a : alerts) {
            a.display();
        }
    }
}