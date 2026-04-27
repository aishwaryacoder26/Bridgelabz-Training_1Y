package LambdaExpression;

public class SmartLightSystem {

    public void activateLight(LightAction action) {
        action.execute();
    }
}