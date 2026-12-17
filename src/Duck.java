public class Duck extends Bird implements Swimmable, Flyable{
    public Duck(String name, int weight, int wingspanCm) {
        super(name, weight, wingspanCm);
    }

    @Override
    public void swim() {
        System.out.println(getName() +" paddles on the water");
    }

    @Override
    public void fly() {
        System.out.println(getName() +" flies low (" +getWingspanCm() +" cm)");
    }
}
