package task2_multilevel_abstract;

public class Fish extends Animal {
    private String habitat;

    public Fish() {
        super();
        this.habitat = "Ocean";
    }

    public Fish(String name, int age, double weight, String habitat) {
        super(name, age, weight);
        this.habitat = habitat;
    }

    public Fish(String name, double weight) {
        super(name, 0, weight);
        this.habitat = "Freshwater";
    }

    public Fish(String name, int age) {
        super(name, age, 0.0);
        this.habitat = "Ocean";
    }

    @Override
    public void eat() {
        System.out.println(name + " the Fish is filter feeding.");
    }

    @Override
    public String getVoice() {
        return "*blub blub* (silent)";
    }

    public void swim() {
        System.out.println(name + " is swimming gracefully.");
    }

    public String getHabitat() { return habitat; }
    public void setHabitat(String habitat) { this.habitat = habitat; }

    @Override
    public String toString() {
        return "Fish [Name: " + name + ", Age: " + age + ", Weight: " + weight + ", Habitat: " + habitat + "]";
    }
}