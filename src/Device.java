public abstract class Device {
    private static int nextId = 1000;
    private final int  id;
    private String     name;
    private boolean    poweredOn;

    public Device(String name) {
        id = nextId++;
        this.name = name;
        poweredOn = false;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    public void turnOn() {
        poweredOn = true;
    }

    public void turnOff() {
        poweredOn = false;
    }

    abstract public void operate();

    @Override
    public String toString() {
        return "Device{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", poweredOn=" + poweredOn +
                '}';
    }
}
