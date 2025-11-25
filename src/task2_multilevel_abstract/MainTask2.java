package task2_multilevel_abstract;

public class MainTask2 {
    public static void main(String[] args) {
        Animal[] animals = new Animal[4];

        animals[0] = new Dog("Buddy", 5, 25.5, "Golden", "Retriever");
        animals[1] = new Pigeon("Pidgey", 2);
        animals[2] = new Blowfish();
        animals[3] = new Dog("Coco", 8, "Poodle");

        System.out.println("\n--- Task 2: Animal Array Demonstration ---");

        for (int i = 0; i < animals.length; i++) {
            Animal currentAnimal = animals[i];
            System.out.println("\nIndex " + i + ": " + currentAnimal.toString());

            currentAnimal.eat();
            System.out.println("Voice: " + currentAnimal.getVoice());

            if (currentAnimal instanceof Dog) {
                ((Dog) currentAnimal).fetch();
            } else if (currentAnimal instanceof Pigeon) {
                ((Pigeon) currentAnimal).deliverMessage();
            } else if (currentAnimal instanceof Blowfish) {
                ((Blowfish) currentAnimal).puffUp();
            }
        }
    }
}