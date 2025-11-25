package task2_multilevel_abstract;

public class Bird extends Animal {
    private String featherColor;
    public Bird() {
        super();
        this.featherColor = "White";
    }
    public Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    public Bird(String name, String featherColor) {
        super(name, 0, 0.0);
        this.featherColor = featherColor;
    }
    public Bird(String name, int age) {
        super(name, age, 0.0);
        this.featherColor = "White";
    }

    @Override
    public void eat() {
        System.out.println(name + " the Bird is eating seeds.");
    }

    @Override
    public String getVoice() {
        return "Chirp chirp";
    }
    public void fly() {
        System.out.println(name + " is flying high.");
    }
    public String getFeatherColor() { return featherColor; }
    public void setFeatherColor(String featherColor) { this.featherColor = featherColor; }

    @Override
    public String toString() {
        return "Bird [Name: " + name + ", Age: " + age + ", Weight: " + weight + ", Feather Color: " + featherColor + "]";
    }
}