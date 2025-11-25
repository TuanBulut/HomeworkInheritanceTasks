package lab8_task_2;

public class MainTask2 {
    public static void main(String[] args) {

        System.out.println("--- Part 1: AnimalBehavior (sleep) ---");
        AnimalBehavior[] behaviors = new AnimalBehavior[3];
        behaviors[0] = new Dog("Rex", 4, "German Shepherd");
        behaviors[1] = new Pigeon("Sky", 1);
        behaviors[2] = new Blowfish("Bloat", 50);

        for (AnimalBehavior ab : behaviors) {
            ab.sleep();
        }
        System.out.println("\n--- Part 2 & 3: Animal Array (move & static name) ---");
        Animal[] animals = new Animal[4];
        animals[0] = new Dog("Buddy", 5, 25.5, "Golden", "Retriever");
        animals[1] = new Pigeon("Pidgey", 2);
        animals[2] = new Blowfish("Puff", 3);
        animals[3] = new Dog("Coco", 8, "Poodle");

        for (Animal animal : animals) {
            animal.move();
            AnimalName.name(animal.getName());

            System.out.println("--------------------------------");
        }
    }
}