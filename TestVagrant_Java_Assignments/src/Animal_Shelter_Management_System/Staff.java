class Staff {
    private int staffId;
    private String name;
    private String role;
    private List<String> tasks;

    public Staff(int staffId, String name, String role) {
        this.staffId = staffId;
        this.name = name;
        this.role = role;
        this.tasks = new ArrayList<>();
    }

    public void assignTask(String task) {
        tasks.add(task);
        System.out.println("Task assigned to " + name + ": " + task);
    }

    public void displayTasks() {
        System.out.println("Tasks for " + name + ":");
        for (String task : tasks) {
            System.out.println("- " + task);
        }
    }

    public String getName() { return name; }
}
