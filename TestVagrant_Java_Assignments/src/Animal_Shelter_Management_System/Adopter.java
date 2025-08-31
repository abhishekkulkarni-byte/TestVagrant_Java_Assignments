class Adopter {
    private int adopterId;
    private String name;
    private String contactInfo;
    private List<Animal> adoptedAnimals;

    public Adopter(int adopterId, String name, String contactInfo) {
        this.adopterId = adopterId;
        this.name = name;
        this.contactInfo = contactInfo;
        this.adoptedAnimals = new ArrayList<>();
    }

    public void adoptAnimal(Animal animal) {
        if (!animal.isAdopted()) {
            adoptedAnimals.add(animal);
            animal.setAdoptionStatus(true);
            System.out.println(name + " adopted " + animal.getName());
        } else {
            System.out.println(animal.getName() + " is already adopted.");
        }
    }

    public void displayAdoptedAnimals() {
        System.out.println(name + "'s Adopted Animals:");
        if (adoptedAnimals.isEmpty()) {
            System.out.println("No animals adopted yet.");
        } else {
            for (Animal animal : adoptedAnimals) {
                animal.displayInfo();
            }
        }
    }

    public String getName() { return name; }
}