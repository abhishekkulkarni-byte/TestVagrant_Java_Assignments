class Bird extends Animal {
    private double wingSpan;
    private boolean canFly;

    public Bird(String name, int age, String healthStatus, boolean adoptionStatus, double wingSpan, boolean canFly) {
        super(name, "Bird", age, healthStatus, adoptionStatus);
        this.wingSpan = wingSpan;
        this.canFly = canFly;
    }

    public double getWingSpan() { return wingSpan; }
    public boolean isCanFly() { return canFly; }

    @Override
    public void displayInfo() {
        System.out.println("Bird: " + getName() +
                ", Age: " + getAge() +
                ", Health: " + getHealthStatus() +
                ", Adopted: " + (isAdopted() ? "Yes" : "No") +
                ", Wing Span: " + wingSpan +
                "m, Can Fly: " + (canFly ? "Yes" : "No"));
    }
}