package Lab2;

public class Counter {

    private static Counter instance;
    private int count;

    private Counter() {
        count = 0;
    }

    public static Counter getInstance() {
        if (instance == null) {
            instance = new Counter();
        }
        return instance;
    }

    public void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

class CounterDemo {
    public static void main(String[] args) {
        Counter counter1 = Counter.getInstance();
        Counter counter2 = Counter.getInstance();

        counter1.increment();
        counter1.increment();

        System.out.println("Counter1 value: " + counter1.getCount()); // 2
        System.out.println("Counter2 value: " + counter2.getCount()); // 2 (same instance)

        System.out.println("Are both counter instances the same? " + (counter1 == counter2));
    }
}
