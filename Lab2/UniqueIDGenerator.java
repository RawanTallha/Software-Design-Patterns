package Lab2;

public class UniqueIDGenerator {
    private static volatile UniqueIDGenerator instance;
    private int currentID;
    private UniqueIDGenerator() {
        currentID = 0;
    }
    public static UniqueIDGenerator getInstance() {
        if (instance == null) {
            synchronized (UniqueIDGenerator.class) {
                if (instance == null) {
                    instance = new UniqueIDGenerator();
                }
            }
        }
        return instance;
    }
    public int generateID() {
        return currentID++;
    }
    public int getID() {
        return currentID;
    }
    public static void main(String[] args) {
        UniqueIDGenerator id1 = UniqueIDGenerator.getInstance();
        UniqueIDGenerator id2 = UniqueIDGenerator.getInstance();

        System.out.println("id1 ID: " + id1.generateID());
        System.out.println("id2 ID: " + id2.generateID());
        System.out.println("id1 ID: " + id1.generateID());

        System.out.println("Are both instances the same? " + (id1 == id2));
    }
}
