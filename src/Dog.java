public class Dog extends Mammal implements AnimalBehavior, AnimalMove{
    private String breed;


    //Constructors
    public Dog(String name, int age, int weight, String gender, String breed) { //
        super(name, age, weight, gender);
        this.breed = breed;
    }

    public Dog(String name, int weight, String gender, String breed){
        super(name, weight, gender);
        this.breed = breed;
    }

    public Dog(int age, String gender, String breed){
        super(age, gender);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public String eat() {
        return "Pisca1";
    }

    @Override
    public String getVoice(){
        return "Pisca2";
    }

    @Override
    public String toString() {
        return "Dog{" + "breed='" + breed +"gender=" + this.getGender() + "name=" + this.getName() + ", age=" + this.getAge() + ", weight=" + this.getWeight() + '}';
    }

    @Override
    public void sleep() {
        System.out.println(this.getName() + "Sleeping");
    }
    @Override
    public void move(){
        System.out.println(this.getName() + " running");
    }

    public void Bite(){
        System.out.println("Bite");
    }
}
