public class Bird extends Animal {
    private String featherColor;


    public Bird(String name, int age, int weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    public Bird(String name, int weight, String featherColor) {
        super(name, weight);
        this.featherColor = featherColor;
    }

    public Bird(int age, String featherColor) {
        super(age);
        this.featherColor = featherColor;
    }

    public String getFeatherColor() {
        return featherColor;
    }

    public void setFeatherColor(String featherColor) {
        this.featherColor = featherColor;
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
        return "Bird{" + "featherColor='" + featherColor + "name=" + this.getName() + ", age=" + this.getAge() + ", weight=" + this.getWeight() + '}';
    }
}