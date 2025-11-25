package lab8_task_2;

public class Pigeon extends Bird implements AnimalBehavior {
    private String pigeonSpecies;

    public Pigeon() {
        super();
        this.pigeonSpecies = "Homing";
    }

    public Pigeon(String name, int age, double weight, String featherColor, String pigeonSpecies) {
        super(name, age, weight, featherColor);
        this.pigeonSpecies = pigeonSpecies;
    }

    public Pigeon(String name, int age) {
        super(name, age);
        this.pigeonSpecies = "City";
    }

    @Override
    public void eat() {
        System.out.println(name + " the Pigeon is pecking breadcrumbs.");
    }

    @Override
    public String getVoice() {
        return "Coo coo";
    }

    public void deliverMessage() {
        System.out.println(name + " is delivering a secret message.");
    }

    @Override
    public void sleep() {
        System.out.println(name + " sleeps on the roof.");
    }

    @Override
    public void move() {
        System.out.println("Pigeon fly");
    }

    public String getPigeonSpecies() { return pigeonSpecies; }
    public void setPigeonSpecies(String pigeonSpecies) { this.pigeonSpecies = pigeonSpecies; }

    @Override
    public String toString() {
        return "Pigeon [Name: " + name + ", Age: " + age + ", Weight: " + weight + ", Feather Color: " + getFeatherColor() + ", Species: " + pigeonSpecies + "]";
    }
}