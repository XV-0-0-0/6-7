public class Main {
    public static void main(String[] args) {
        Animal[] zoo = new Animal[9];
        Dog Ahan = new Dog("Ahan", 3, 20, "Male", "Berman");
        zoo[0]= Ahan;
        Dog pes = new Dog(7, "Male", "Doberman");
        zoo[1]= pes;
        Pigeon gray = new Pigeon(8, "blue", "European");
        zoo[2] = gray;
        Pigeon green = new Pigeon("Greenie",9, "green", "Tropical");
        zoo[3] = green;
        Blowfish Nemo = new Blowfish(2, "gray", true);
        zoo[4] = Nemo;
        Blowfish Nemo2 = new Blowfish("Nemo2",2,1, "green", true);
        zoo[5] = Nemo2;
        Mammal mammal = new Mammal("Mammal", 2, 27, "Mammal");
        zoo[6] = mammal;
        Bird bird = new Bird("Bird", 3, 1, "Green");
        zoo[7] = bird;
        Fish fish = new Fish("Fish", 1, 2, "Dark");
        zoo[8] = fish;
        System.out.println(zoo[0].getVoice());
        System.out.println(zoo[1].eat());
        System.out.println(zoo[2].getVoice());
        System.out.println(zoo[3].eat());
        System.out.println(zoo[4].getVoice());
        System.out.println(zoo[5].eat());
        System.out.println(zoo[6].getVoice());
        System.out.println(zoo[7].eat());
        System.out.println(zoo[8].getVoice());

        AnimalBehavior[] animalBehavior = new AnimalBehavior[3];
        animalBehavior[0] = new Dog("Ahan", 3, 20, "Male", "Berman");
        animalBehavior[1] = new Pigeon("Greenie",9, "green", "Tropical");
        animalBehavior[2] = new Blowfish("Nemo2",2,1, "green", true);
        animalBehavior[0].sleep();
        animalBehavior[1].sleep();
        animalBehavior[2].sleep();



        for (Animal animal: zoo){
            AnimalName.name(animal, animal.getName());
            animal.move(zoo);
            animal.getVoice();
            animal.eat();
        }
    }
}