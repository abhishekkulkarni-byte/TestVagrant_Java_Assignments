class Dog extends Animal {
    private String breed;
    private boolean trained;

    public Dog(String name, int age, String healthStatus, boolean adoptionStatus, String breed, boolean trained) {
        super(name, "Dog", age, healthStatus, adoptionStatus);
        this.breed = breed;
        this.trained = trained;
    }

    public String getBreed() { return breed; }
    public boolean isTrained() { return trained; }

    @Override
    public void displayInfo() {
        System.out.println("Dog: " + getName() +
                ", Age: " + getAge() +
                ", Health: " + getHealthStatus() +
                ", Adopted: " + (isAdopted() ? "Yes" : "No") +
                ", Breed: " + breed +
                ", Trained: " + (trained ? "Yes" : "No"));
    }
}