package singleton;

public class AirforceOne {
    /* solo instance of the class */
    public static AirforceOne instance;

    /*Constructor make private so then only can accessible to member of the class*/
    private AirforceOne(){}

    /* getInstance method can be access out of the class without creating instance of the class(using class name)
    *  Only instantiate the object when needed. */
    public static AirforceOne getInstance(){
        return instance==null?instance=new AirforceOne():instance;
    }
}
