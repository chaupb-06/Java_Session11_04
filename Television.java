package hwss1104;

public class Television extends Device implements Connectable {
    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    public void connectWifi() {
        System.out.println("TV " + getName() + " is connecting to wifi");
    }

    @Override
    void turnOn() {
        System.out.println("TV " + getName() + " is turning on");
    }

    @Override
    void turnOff() {
        System.out.println("TV " + getName() + " is turning off");
    }
}
