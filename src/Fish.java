public class Fish extends  Animal {
    private String scaleColor;

    public Fish(String name, int age, int weight, String scaleColor) {
        super(name, age, weight);
        this.scaleColor = scaleColor;
    }

    public Fish(String name, int weight, String scaleColor){
        super(name, weight);
        this.scaleColor = scaleColor;
    }

    public Fish(int age, String scaleColor){
        super(age);
        this.scaleColor = scaleColor;
    }

    public String getScaleColor() {
        return scaleColor;
    }

    public void setScaleColor(String scaleColor) {
        this.scaleColor = scaleColor;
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
        return "Fish{" + "scaleColor='" + scaleColor +"name=" + this.getName() + ", age=" + this.getAge() + ", weight=" + this.getWeight() + '}';
    }
}
