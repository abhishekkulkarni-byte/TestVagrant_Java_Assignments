class AnimalShelter {
    private List<Animal> animals;
    private List<Staff> staffMembers;
    private List<Adopter> adopters;

    public AnimalShelter() {
        animals = new ArrayList<>();
        staffMembers = new ArrayList<>();
        adopters = new ArrayList<>();
    }

    // Add animal
    public void addAnimal(Animal animal) {
        animals.add(animal);
        System.out.println(animal.getName() + " the " + animal.getSpecies() + " added to shelter.");
    }

    // Add staff
    public void addStaff(Staff staff) {
        staffMembers.add(staff);
        System.out.println("Staff member " + staff.getName() + " added.");
    }

    // Add adopter
    public void addAdopter(Adopter adopter) {
        adopters.add(adopter);
        System.out.println("Adopter " + adopter.getName() + " registered.");
    }

    // List all animals by type
    public void displayAnimalsByType() {
        System.out.println("=== Dogs ===");
        for (Animal a : animals) if (a instanceof Dog) a.displayInfo();
        System.out.println("=== Cats ===");
        for (Animal a : animals) if (a instanceof Cat) a.displayInfo();
        System.out.println("=== Birds ===");
        for (Animal a : animals) if (a instanceof Bird) a.displayInfo();
    }

    // Filter by adoption status
    public void displayAnimalsByStatus(boolean adopted) {
        System.out.println(adopted ? "=== Adopted Animals ===" : "=== Available Animals ===");
        for (Animal a : animals) {
            if (a.isAdopted() == adopted) a.displayInfo();
        }
    }

    // Find animal by name
    public Animal findAnimalByName(String name) {
        for (Animal a : animals) {
            if (a.getName().equalsIgnoreCase(name)) return a;
        }
        return null;
    }

    // Find adopter by name
    public Adopter findAdopterByName(String name) {
        for (Adopter a : adopters) {
            if (a.getName().equalsIgnoreCase(name)) return a;
        }
        return null;
    }

    // Find staff by name
    public Staff findStaffByName(String name) {
        for (Staff s : staffMembers) {
            if (s.getName().equalsIgnoreCase(name)) return s;
        }
        return null;
    }
}