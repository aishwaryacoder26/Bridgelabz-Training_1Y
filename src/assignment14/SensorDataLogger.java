package assignment14;
import java.util.ArrayList;

public class SensorDataLogger {

    public static void logData(Double value) {
        System.out.println("Stored value: " + value);
    }

    public static void main(String[] args) {

        double primitiveTemp = 36.5;
        Double wrapperTemp = 40.2;
        logData(primitiveTemp);

        logData(wrapperTemp);

        ArrayList<Double> dataList = new ArrayList<>();
        dataList.add(primitiveTemp);
        dataList.add(wrapperTemp);
        double firstValue = dataList.get(0);
        double secondValue = dataList.get(1);

        System.out.println("First value (auto-unboxed): " + firstValue);
        System.out.println("Second value (auto-unboxed): " + secondValue);
    }
}