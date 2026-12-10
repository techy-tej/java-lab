// Q12: Enum with constructor, method and a thread simulating a traffic light
enum TrafficLight {
    RED(3), GREEN(2), YELLOW(1);        // duration in seconds

    private final int duration;

    TrafficLight(int duration) {
        this.duration = duration;
    }

    int getDuration() { return duration; }

    TrafficLight next() {
        switch (this) {
            case RED:   return GREEN;
            case GREEN: return YELLOW;
            default:    return RED;
        }
    }
}

class SignalThread extends Thread {
    public void run() {
        TrafficLight state = TrafficLight.RED;
        for (int i = 1; i <= 10; i++) {
            System.out.println("Change " + i + ": " + state + " for " + state.getDuration() + " sec");
            try {
                Thread.sleep(state.getDuration() * 1000L);
            } catch (InterruptedException e) { }
            state = state.next();
        }
    }
}

public class Q12 {
    public static void main(String[] args) throws InterruptedException {
        // values() and ordinal()
        for (TrafficLight t : TrafficLight.values()) {
            System.out.println(t + " ordinal = " + t.ordinal());
        }
        // valueOf()
        TrafficLight t = TrafficLight.valueOf("GREEN");
        System.out.println("valueOf(\"GREEN\") = " + t + ", duration = " + t.getDuration());

        SignalThread s = new SignalThread();
        s.start();
        s.join();
    }
}
