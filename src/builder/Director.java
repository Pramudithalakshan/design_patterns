package builder;

public class Director {
    AircraftBuilder aircraftBuilder;
/*
Decides the order and decides which steps are needed
* */
    public Director(AircraftBuilder aircraftBuilder){
        this.aircraftBuilder=aircraftBuilder;
    }
    public void construct(boolean isPassenger) {
        aircraftBuilder.buildCockpit();
        aircraftBuilder.buildEngine();
        aircraftBuilder.buildWings();
        if(isPassenger)aircraftBuilder.buildBathroom();
    }
}
