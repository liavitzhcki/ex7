public class Dolphin extends Animal implements Swimmable{
    public Dolphin(String name, int weight) {
        super(name, weight);
    }

    @Override
    public int dailyFoodGrams() {
        return 60 * getWeight();
    }

    @Override
    public void swim() {
        System.out.println(getName() +" dives underwater");
    }
}
