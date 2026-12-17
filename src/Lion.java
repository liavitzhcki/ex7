public class Lion extends Animal{
    public Lion(String name, int weight) {
        super(name, weight);
    }

    @Override
    public int dailyFoodGrams() {
        return 50 * getWeight();
    }
}
