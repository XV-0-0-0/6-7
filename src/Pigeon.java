public class Pigeon extends Bird implements AnimalBehavior{
    private String species;

    //Constructors
    public Pigeon(String name, int age, int weight, String featherColor, String species){
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(String name, int weight, String featherColor, String species){
        super(name, weight, featherColor);
        this.species = species;
    }

    public Pigeon(int age, String featherColor, String species){
        super(age, featherColor);
        this.species = species;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public void Bite(){
       System.out.println("Bite");
    }

    @Override
    public String eat() {
        return "pisun1";
    }

    @Override
    public String getVoice(){
        return "Pisca2";
    }

    @Override
    public String toString() {
        return "Pigeon{" + "species='" + species + "featherColor='" + getFeatherColor() + "name=" + this.getName() + ", age=" + this.getAge() + ", weight=" + this.getWeight() + '}';
    }

    @Override
    public void sleep() {
        System.out.println(this.getName() + "Sleeping");
    }
    @Override
    public void move(){
        System.out.println(this.getName() + " flying");
    }
}
