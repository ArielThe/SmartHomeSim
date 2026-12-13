final class SmartLock extends Device {
    private boolean locked;

    public SmartLock(String name) {
        super(name);
        locked = true;
    }

    public void lock() {
        locked = true;
    }

    public void unlock() {
        locked = false;
    }

    public void operate() {
        if (locked) {
            System.out.println("locked");
        } else {
            System.out.println("unlocked");
        }
    }

    @Override
    public String toString() {
        return super.toString() +
                ", locked=" + locked +
                '}';
    }
}