public class Eagle extends Bird implements Flyable{
    public Eagle(String name, int weight, int wingspanCm) {
        super(name, weight, wingspanCm);
    }

    @Override
    public void fly() {
        System.out.println(getName() +" soars high (" +getWingspanCm() +" cm)");
    }
}
