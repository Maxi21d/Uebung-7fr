package h1;

public class H1_main {
    public static void main(String[] args) {
        Zahl Test = new Zahl();
        Test.num = 101;
        Test.setEven();
        Test.setPositive();
        Test.setSmall();
        System.out.println("Ist gerade? " + Test.even);
        System.out.println("Ist positiv? " + Test.positive);
        System.out.println("Ist kleiner 100? " + Test.small);

    }
}
