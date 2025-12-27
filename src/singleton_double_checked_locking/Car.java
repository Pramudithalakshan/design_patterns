package singleton_double_checked_locking;

import singleton.AirforceOne;

public class Car {
    public static Car instance;
    private Car(){}
    public static Car getInstance(){
        if(instance==null){
            synchronized (Car.class){
                if (instance==null){
                    instance=new Car();
                }
            }
        }
        return instance;
    }
}
