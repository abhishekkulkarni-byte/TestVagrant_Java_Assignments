abstract class Animal {
    private String name;
    private String species;
    private int age;
    private String healthStatus;
    private boolean adoptionStatus; // true = adopted, false = available

    public Animal(String name, String species, int age, String healthStatus, boolean adoptionStatus) {
        this.name = name;
        this.species = species;
        this.age = age;
        this.healthStatus = healthStatus;
        this.adoptionStatus = adoptionStatus;
    }

    // Encapsulation: Getters and Setters
    public String getName() { return name; }
    public String getSpecies() { return species; }
    public int getAge() { return age; }
    public String getHealthStatus() { return healthStatus; }
    public boolean isAdopted() { return adoptionStatus; }

    public void setHealthStatus(String status) { this.healthStatus = status; }
    public void setAdoptionStatus(boolean status) { this.adoptionStatus = status; }

    // Abstraction & Polymorphism
    public abstract void displayInfo();

    public void updateHealthStatus(String status) {
        setHealthStatus(status);
        System.out.println("Health status updated for " + name + " to: " + status);
    }
}