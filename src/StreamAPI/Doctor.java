package StreamAPI;

public class Doctor {
    public String name;
    public String specialty;
    public boolean availableWeekend;

    public Doctor(String name, String specialty, boolean availableWeekend) {
        this.name = name;
        this.specialty = specialty;
        this.availableWeekend = availableWeekend;
    }
}