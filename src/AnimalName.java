public interface AnimalName {
    static void name(Object ob, String name){
        System.out.println(ob.getClass().getSimpleName() + " name: " + name);
    }
}
