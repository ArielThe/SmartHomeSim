public class SmartHomeManager {
    private Device[] generateDevices() {
        Device[] devices = {
                new SmartLight("Living Room Light").setBrightness(80).setTemperature(4000),
                new SmartLight("Kitchen Light").setBrightness(60).setTemperature(5000),
                new RGBLight("Gaming Room Light").setColor("Blue").setBrightness(90).setTemperature(3500),
                new RGBLight("Bedroom Light").setColor("Purple").setBrightness(30).setTemperature(2700),
                new Thermostat("Living Room AC"),
                new Thermostat("Bedroom AC"),
                new SecurityCamera("Entrance Camera"),
                new SecurityCamera("Garden Camera"),
                new SmartLock("Front Door"),
                new SmartLock("Back Door")
        };
        ((Thermostat)devices[4]).setTargetTemperature(24);
        ((Thermostat)devices[5]).setTargetTemperature(20);
        ((SecurityCamera)devices[6]).setNightVision(true);
        ((SmartLock)devices[9]).unlock();
        return devices;
    }

    public void printDevices(Device[] devices) {
        for (Device d: devices) {
            System.out.println(d.toString());
        }
    }

    public void operateActiveDevices(Device[] devices) {
        for (Device d: devices) {
            if (d.isPoweredOn()) {
                d.operate();
            }
        }
    }

    public int countActiveDevices(Device[] devices) {
        int activeCount = 0;
        for (Device d: devices) {
            if (d.isPoweredOn()) {
                activeCount++;
            }
        }

        return activeCount;
    }

    public void turnOffAllDevices(Device[] devices) {
        for (Device d: devices) {
            d.turnOff();
        }
    }

    public void start() {
        Device[] devices = generateDevices();

        printDevices(devices);

        devices[0].turnOn();
        devices[2].turnOn();
        devices[4].turnOn();
        devices[6].turnOn();
        devices[9].turnOn();

        System.out.println(countActiveDevices(devices));

        operateActiveDevices(devices);

        devices[2].turnOff();
        System.out.println(countActiveDevices(devices));

        turnOffAllDevices(devices);
        System.out.println(countActiveDevices(devices));

        printDevices(devices);
    }
}
