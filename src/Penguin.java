public class Penguin extends Bird implements Swimmable{
    public Penguin(String name, int weight, int wingspanCm) {
        super(name, weight, wingspanCm);
    }

    @Override
    public int dailyFoodGrams() {
        return super.dailyFoodGrams() + 200;
    }

    @Override
    public void swim() {
        System.out.println(getName() +" swims under the ice");
    }
}
