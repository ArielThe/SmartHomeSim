class SecurityCamera extends Device {
    private boolean nightVision;

    public SecurityCamera(String name) {
        super(name);
        nightVision = false;
    }

    public void setNightVision(boolean enabled) {
        nightVision = enabled;
    }

    public void operate() {
        System.out.println("Camera is recording");
        if (nightVision) {
            System.out.println("night vision on");
        } else {
            System.out.println("night vision off");
        }
    }

    @Override
    public String toString() {
        return super.toString() +
                ", nightVision=" + nightVision +
                '}';
    }
}