public class Zoo {
    public static int feedAll(Animal[] animals) {
        int sum = 0;
        for (Animal animal : animals) {
            animal.feed();
            sum += animal.dailyFoodGrams();
        }
        return sum;
    }
    public static void startSwimming(Swimmable[] swimmers) {
        for (Swimmable swimmer : swimmers) {
            swimmer.swim();
        }
    }
    public static void startFlying(Flyable[] flyers) {
        for (Flyable flyer : flyers) {
            flyer.fly();
        }
    }

    void main() {
        Animal[] animals = {
                new Lion("Leo", 120),
                new Duck("Sunny", 2, 80),
                new Penguin("Pip", 12, 70),
                new Eagle("Sky", 5, 190),
                new Dolphin("Coral", 150),
                new Duck("Rio", 3, 95)
        };
        System.out.println("=== Feeding ===");
        int total = feedAll(animals);
        System.out.println("Total food: " +total +" g");
        System.out.println();

        int swimCount = 0;
        int flyCount = 0;
        for (Animal animal : animals) {
            if (animal instanceof Swimmable)
                swimCount++;
            if (animal instanceof Flyable)
                flyCount++;
        }

        Swimmable[] swimmers = new Swimmable[swimCount];
        Flyable[] flyers = new Flyable[flyCount];
        int j = 0, k = 0;
        for (Animal animal : animals) {
            if (animal instanceof Swimmable)
                swimmers[j++] = (Swimmable) animal;
            if (animal instanceof Flyable)
                flyers[k++] = (Flyable) animal;
        }

        System.out.println("=== Swimming ===");
        startSwimming(swimmers);
        System.out.println();

        System.out.println("=== Flying ===");
        startFlying(flyers);
        System.out.println();
    }
}


//המתודה feed() מוגדרת בAnimal, המימושים של dailyFoodGrams() שמשתתפים בחישוב הם של המחלקות Penguin ו- Bird
//כיוון שמחלקה אבסטרקטית עדיין יכולה לממש פעולות, ולא חובה שיהיה בהן רק פעולות אבסטרקטיות
//הקריאה a.fly() לא תעבור קומפילציה, ניתן להפעיל את המתודה בצורה בטוחה כך:
//if (a instanceof Flyable)
//        ((Flyable) a).fly();
//הבעיה הייתה שגם Penguin היה מוגדר כ-Flyable ויכול לממש את fly(), למרות שהוא לא יכול לעוף