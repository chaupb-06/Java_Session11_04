package hwss1104;

public class SmartPhone extends Device implements Chargeable, Connectable{
    public SmartPhone(int id, String name) {
        super(id, name);
    }

    @Override
    public void charge() {
        System.out.println("SmartPhone " + getName() + " is charging");
    }

    @Override
    void turnOn() {
        System.out.println("SmartPhone " + getName() + " is turning on");
    }

    @Override
    void turnOff() {
        System.out.println("SmartPhone " + getName() + " is turning off");
    }

    @Override
    public void connectWifi() {
        System.out.println("SmartPhone " + getName() + " is connecting to wifi");
    }
}
