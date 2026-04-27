package LambdaExpression;

public class HomeAutomation {
    public static void main(String[] args) {

        SmartLightSystem system = new SmartLightSystem();

        LightAction motionTrigger = () -> {
            System.out.println("Motion detected → Lights ON (Bright White)");
        };

        LightAction timeTrigger = () -> {
            System.out.println("Evening time → Lights ON (Warm Yellow)");
        };

        LightAction voiceTrigger = () -> {
            System.out.println("Voice command → Lights ON (Custom Color)");
        };

        system.activateLight(motionTrigger);
        system.activateLight(timeTrigger);
        system.activateLight(voiceTrigger);

        system.activateLight(() ->
                System.out.println("Night mode → Dim Lights ON")
        );
    }
}