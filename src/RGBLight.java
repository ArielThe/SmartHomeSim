class RGBLight extends SmartLight {
    private String color;

    public RGBLight(String name) {
        super(name);
        color = "White";
    }

    public RGBLight setColor(String color) {
        this.color = color;

        return this;
    }

    public void operate() {
        super.operate();
        System.out.println("\nColor: " + color);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", color=" + color +
                '}';
    }


}