class Cat extends Animal {
    private String color;
    private boolean indoor;

    public Cat(String name, int age, String healthStatus, boolean adoptionStatus, String color, boolean indoor) {
        super(name, "Cat", age, healthStatus, adoptionStatus);
        this.color = color;
        this.indoor = indoor;
    }

    public String getColor() { return color; }
    public boolean isIndoor() { return indoor; }

    @Override
    public void displayInfo() {
        System.out.println("Cat: " + getName() +
                ", Age: " + getAge() +
                ", Health: " + getHealthStatus() +
                ", Adopted: " + (isAdopted() ? "Yes" : "No") +
                ", Color: " + color +
                ", Indoor: " + (indoor ? "Yes" : "No"));
    }
}