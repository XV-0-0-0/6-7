public class Mammal extends Animal {
    private String gender;

    public Mammal(String name, int age, int weight, String gender) {
        super(name, age, weight);
        this.gender = gender;
    }

    public Mammal(String name, int weight, String gender){
        super(name, weight);
        this.gender = gender;
    }

    public Mammal(int age, String gender){
        super(age);
        this.gender = gender;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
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
        return "Mammal{" + "gender=" + gender + "name=" + this.getName() + ", age=" + this.getAge() + ", weight=" + this.getWeight() +'}';
    }
}
