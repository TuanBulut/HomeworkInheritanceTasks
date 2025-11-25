package task2_multilevel_abstract;

public class Blowfish extends Fish {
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

    public int getSpineCount() { return spineCount; }
    public void setSpineCount(int spineCount) { this.spineCount = spineCount; }

    @Override
    public String toString() {
        return "Blowfish [Name: " + name + ", Age: " + age + ", Weight: " + weight + ", Habitat: " + getHabitat() + ", Spine Count: " + spineCount + "]";
    }
}