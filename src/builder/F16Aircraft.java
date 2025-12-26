package builder;

public class F16Aircraft implements Aircraft{
    private String cockpit;
    private String engine;
    private String wings;
    private int bathroom;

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
        this.bathroom=bathroom;
    }

    @Override
    public void showSpecification() {
        System.out.println("F16 "+engine);
        System.out.println("F16 "+cockpit);
        System.out.println("F16 "+wings);
        System.out.println("F16 "+bathroom);
    }
}
