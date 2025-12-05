package h3;

public class H3_main {
    public static void main(String[] args) {
        Mensch Paula = new Mensch();
        Paula.setName("Paula");
        Paula.setGebJahr(2005);
        Paula.setAlter();
        System.out.println("Paula: " + "Geburtsjahr: "+Paula.getGebJahr() + " Alter:  " + Paula.getAlter());

    }
}
