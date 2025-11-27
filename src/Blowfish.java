public class Blowfish extends Fish implements AnimalBehavior, AnimalMove{
    private boolean isPoisonous;

    //Constructors
    public Blowfish(String name, int age, int weight, String scaleColor, boolean isPoisonous) {
        super(name, age, weight, scaleColor);
        this.isPoisonous = isPoisonous;
    }

    public Blowfish(int age, String scaleColor, boolean isPoisonous){
        super(age, scaleColor);
        this.isPoisonous = isPoisonous;
    }

    public Blowfish(String name, int weight, String scaleColor, boolean isPoisonous){
        super(name, weight, scaleColor);
        this.isPoisonous = isPoisonous;
    }

    public boolean isPoisonous() {
        return isPoisonous;
    }

    public void setPoisonous(boolean poisonous) {
        isPoisonous = poisonous;
    }

    public void Bite(){
        System.out.println("Bite");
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
        return "Blowfish{" + "isPoisonous=" + isPoisonous + "scaleColor='" + getScaleColor() +"name=" + this.getName() + ", age=" + this.getAge() + ", weight=" + this.getWeight() +'}';
    }

    @Override
    public void sleep() {
        System.out.println(this.getName() + "Sleeping");
    }
    @Override
    public void move(){
        System.out.println(this.getName() + "  swiming");
    }
}
