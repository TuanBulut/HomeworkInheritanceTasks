package lab8_task_2;

public class Blowfish extends Fish implements AnimalBehavior {
    private int spineCount;

    public Blowfish() {
        super();
        this.spineCount = 100;
    }

    public Blowfish(String name, int age, double weight, String habitat, int spineCount) {
        super(name, age, weight, habitat);
        this.spineCount = spineCount;
    }

    public Blowfish(String name, int spineCount) {
        super(name, 0);
        this.spineCount = spineCount;
    }

    @Override
    public void eat() {
        System.out.println(name + " the Blowfish is cracking shellfish.");
    }

    @Override
    public String getVoice() {
        return "*No sound, just bubbles*";
    }

    public void puffUp() {
        System.out.println(name + " is puffing up in defense! It has " + spineCount + " spines.");
    }

    // From AnimalBehavior Interface
    @Override
    public void sleep() {
        System.out.println(name + " sleeps under a rock.");
    }

    @Override
    public void move() {
        System.out.println("Blowfish swim");
    }

    public int getSpineCount() { return spineCount; }
    public void setSpineCount(int spineCount) { this.spineCount = spineCount; }

    @Override
    public String toString() {
        return "Blowfish [Name: " + name + ", Age: " + age + ", Weight: " + weight + ", Habitat: " + getHabitat() + ", Spine Count: " + spineCount + "]";
    }
}