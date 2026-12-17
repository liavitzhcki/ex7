public abstract class Animal {
    private String name;
    private int weight;

    public Animal(String name, int weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }

    public abstract int dailyFoodGrams();

    public final void feed() {
        System.out.println(name + " eats " + dailyFoodGrams() + " g");
    }
}
