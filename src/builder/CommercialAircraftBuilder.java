package builder;

public class CommercialAircraftBuilder extends AircraftBuilder{
    private CommercialAircraft aircraft = new CommercialAircraft();
    @Override
    void buildCockpit() {
        aircraft.setCockpit("Build cockpit");
    }

    @Override
    void buildEngine() {
        aircraft.setEngine("Build engine");
    }

    @Override
    void buildWings() {
        aircraft.setWings("Build wings");
    }

    @Override
    public void buildBathroom() {
        aircraft.setBathroom(10);
    }

    @Override
    public Aircraft getResult() {
        return aircraft;
    }
}
