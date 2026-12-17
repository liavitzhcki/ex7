public abstract class Bird extends Animal {
    private int wingspanCm;

    public Bird(String name, int weight, int wingspanCm) {
        super(name, weight);
        this.wingspanCm = wingspanCm;
    }

    public int getWingspanCm() {
        return wingspanCm;
    }

    @Override
    public int dailyFoodGrams() {
        return 100 * getWeight();
    }
}
