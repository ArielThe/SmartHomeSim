class Thermostat extends Device {
    private int targetTemperature;

    public Thermostat(String name) {
        super(name);
        targetTemperature = 22;
    }

    public void setTargetTemperature(int value) {
        if (value >= 16 && value <= 30) {
            targetTemperature = value;
        }
    }

    public void operate() {
        System.out.println("Thermostat is changing temperature to " +
                targetTemperature + " degrees");
    }

    @Override
    public String toString() {
        return super.toString() +
                ", targetTemperature=" + targetTemperature +
                '}';
    }
}