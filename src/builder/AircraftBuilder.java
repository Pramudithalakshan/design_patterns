package builder;
/*
Person who build the aircraft

know how to create aircraft
not decide which steps to call
 */
public abstract class AircraftBuilder {
    abstract void buildCockpit();
    abstract void buildEngine();
    abstract void buildWings();
    public void buildBathroom(){
        System.out.println("Building bathroom");
    }
    public abstract Aircraft getResult();
}
