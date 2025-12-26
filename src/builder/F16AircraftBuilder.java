package builder;

public class F16AircraftBuilder extends AircraftBuilder{
    private String cockpit;
    private String engine;
    private String wings;
    private F16Aircraft f16Aircraft = new F16Aircraft();
    @Override
    void buildCockpit() {
        f16Aircraft.setCockpit("Cockpit");
    }

    @Override
    void buildEngine() {
        f16Aircraft.setEngine("Engine");
    }

    @Override
    void buildWings() {
        f16Aircraft.setWings("Wings");
    }

    @Override
    public Aircraft getResult() {
        return f16Aircraft;
    }
}
