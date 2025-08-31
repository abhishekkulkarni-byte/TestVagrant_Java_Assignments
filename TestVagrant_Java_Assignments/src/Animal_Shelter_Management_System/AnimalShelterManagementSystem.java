public class AnimalShelterManagementSystem {
    public static void main(String[] args) {
        AnimalShelter shelter = new AnimalShelter();

        // Add staff members
        Staff alice = new Staff(1, "Alice", "Caretaker");
        Staff bob = new Staff(2, "Bob", "Veterinarian");
        shelter.addStaff(alice);
        shelter.addStaff(bob);

        // Add animals
        Dog rex = new Dog("Rex", 3, "Healthy", false, "Labrador", true);
        Cat kitty = new Cat("Kitty", 2, "Healthy", false, "White", true);
        Bird tweety = new Bird("Tweety", 1, "Sick", false, 0.3, true);
        shelter.addAnimal(rex);
        shelter.addAnimal(kitty);
        shelter.addAnimal(tweety);

        // Add adopter
        Adopter john = new Adopter(1, "John", "john@email.com");
        shelter.addAdopter(john);

        // Assign tasks to staff
        alice.assignTask("Feed all animals");
        bob.assignTask("Check health of Tweety");

        // View all animals grouped by type
        shelter.displayAnimalsByType();

        // Filter animals by available/adopted
        shelter.displayAnimalsByStatus(false); // Available
        shelter.displayAnimalsByStatus(true);  // Adopted

        // Staff updates animal health
        Animal bird = shelter.findAnimalByName("Tweety");
        if (bird != null) bob.assignTask("Give medicine to Tweety");
        if (bird != null) bird.updateHealthStatus("Recovering");

        // Adoption process
        Animal dog = shelter.findAnimalByName("Rex");
        if (dog != null) john.adoptAnimal(dog);

        // Display adopted animals
        john.displayAdoptedAnimals();

        // Display available animals after adoption
        shelter.displayAnimalsByStatus(false);
    }
}