public abstract class Animal implements AnimalMove {
    private String __name;
    private int __age;
    private int __weight;

    public Animal(String name, int age, int weight) {
        this.__name = name;
        this.__age = age;
        this.__weight = weight;
    }
    public Animal(String name, int weight) {
        this.__name = name;
        this.__weight = weight;
    }
    public Animal(int age) {
        this.__age = age;
    }
    public abstract String eat();
    public abstract String getVoice();

    public String getName() {
        return __name;
    }
    public void setName(String name) {
        this.__name = name;
    }
    public int getAge() {
        return __age;
    }
    public void setAge(int age) {
        this.__age = age;
    }
    public int getWeight() {
        return __weight;
    }
    public void setWeight(int weight) {
        this.__weight = weight;
    }

    @Override
    public String toString() {
        return "Animal{" + "name=" + __name + ", age=" + __age + ", weight=" + __weight + '}';
    }
    @Override
    public void move(Object ob){
        System.out.println("Animal is moving");
    }
}