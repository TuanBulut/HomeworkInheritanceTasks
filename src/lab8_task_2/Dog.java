package lab8_task_2;

public class Dog extends Mammal implements AnimalBehavior {
    private String species;

    public Dog() {
        super();
        this.species = "Mixed";
    }

    public Dog(String name, int age, double weight, String furColor, String species) {
        super(name, age, weight, furColor);
        this.species = species;
    }

    public Dog(String name, int age, String species) {
        super(name, age);
        this.species = species;
    }
    @Override
    public void eat() {
        System.out.println(name + " the Dog is chewing on a bone.");
    }
    @Override
    public String getVoice() {
        return "Woof! Woof!";
    }

    public void fetch() {
        System.out.println(name + " is fetching a ball.");
    }
    @Override
    public void sleep() {
        System.out.println(name + " sleeps in the kennel.");
    }
    @Override
    public void move() {
        System.out.println("Dog run");
    }

    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }

    @Override
    public String toString() {
        return "Dog [Name: " + name + ", Age: " + age + ", Weight: " + weight + ", Fur Color: " + getFurColor() + ", Species: " + species + "]";
    }
}