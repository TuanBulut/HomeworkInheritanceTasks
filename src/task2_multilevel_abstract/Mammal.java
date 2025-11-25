package task2_multilevel_abstract;

public class Mammal extends Animal {
    private String furColor;
    public Mammal() {
        super();
        this.furColor = "Brown";
    }

    public Mammal(String name, int age, double weight, String furColor) {
        super(name, age, weight);
        this.furColor = furColor;
    }
    public Mammal(String name, String furColor) {
        super(name, 0, 0.0);
        this.furColor = furColor;
    }
    public Mammal(String name, int age) {
        super(name, age, 0.0);
        this.furColor = "Brown";
    }

    @Override
    public void eat() {
        System.out.println(name + " the Mammal is grazing.");
    }

    @Override
    public String getVoice() {
        return "Generic Mammal sound";
    }

    public void suckle() {
        System.out.println(name + " is suckling.");
    }

    public String getFurColor() { return furColor; }
    public void setFurColor(String furColor) { this.furColor = furColor; }

    @Override
    public String toString() {
        return "Mammal [Name: " + name + ", Age: " + age + ", Weight: " + weight + ", Fur Color: " + furColor + "]";
    }
}