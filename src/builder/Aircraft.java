package builder;
/*
This is the aircraft object
* */
public interface Aircraft {
    void setEngine(String engine);
    void setWings(String wings);
    void setCockpit(String cockpit);
    void setBathroom(int count);
    void showSpecification();
}
