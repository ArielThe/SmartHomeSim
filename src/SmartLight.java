class SmartLight extends Device {
    private int brightness;
    private int temperature;

    public SmartLight(String name) {
        super(name);
        brightness = 50;
        temperature = 3000;
    }

    public int getBrightness() {
        return brightness;
    }

    public SmartLight setBrightness(int brightness) {
        if (brightness >= 0 && brightness <= 100) {
            this.brightness = brightness;
        }

        return this;
    }

    public int getTemperature() {
        return temperature;
    }

    public SmartLight setTemperature(int temperature) {
        if (temperature >= 2700 && temperature <= 6500) {
            this.temperature = temperature;
        }

        return this;
    }

    public void operate() {
        System.out.println("Device name: " + super.getName() +
                "\nBrightness: " + brightness +
                "\nTemperature: "  + temperature);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", brightness=" + brightness +
                ", temperature=" + temperature +
                '}';
    }
}