package builder;

public class CommercialAircraft implements Aircraft{
    private String engine;
    private String wings;
    private String cockpit;
    private int count;

    @Override
    public void setEngine(String engine) {
        this.engine=engine;
    }

    @Override
    public void setWings(String wings) {
        this.wings=wings;
    }

    @Override
    public void setCockpit(String cockpit) {
        this.cockpit=cockpit;
    }

    @Override
    public void setBathroom(int count) {
        this.count=count;
    }

    @Override
    public void showSpecification() {
        System.out.println("Commercial Aircraft");
        System.out.println("Engine: "+engine);
        System.out.println("Wings: "+wings);
        System.out.println("Cockpit: "+cockpit);
        System.out.println("Bathroom: "+count);
    }
}
