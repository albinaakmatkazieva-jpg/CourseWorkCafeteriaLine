import java.util.*;
public class Main {

    static ArrayDeque<String> line = new ArrayDeque<>();
    static HashMap<String, Integer> arrivalTime = new HashMap<>();

    static int currentTime = 0;
    static long totalWait = 0;
    static int servedCount = 0;

    public static void main(String[] args) {

        timingExperiment();

        Scanner sc = new Scanner(System.in);

        System.out.println("Cafeteria Line Manager — type HELP for commands");

        while (true) {

            System.out.print("> ");
            String input = sc.nextLine().trim();

            if (input.isEmpty()) continue;

            String[] parts = input.split(" ");
            String command = parts[0].toUpperCase();

            switch (command) {

                case "HELP":
                    help();
                    break;

                case "ARRIVE":
                    if (parts.length < 2) {
                        System.out.println("Usage: ARRIVE <name>");
                    } else {
                        arrive(parts[1]);
                    }
                    break;

                case "VIP_ARRIVE":
                    if (parts.length < 2) {
                        System.out.println("Usage: VIP_ARRIVE <name>");
                    } else {
                        vipArrive(parts[1]);
                    }
                    break;

                case "SERVE":
                    serve();
                    break;

                case "LEAVE":
                    if (parts.length < 2) {
                        System.out.println("Usage: LEAVE <name>");
                    } else {
                        leave(parts[1]);
                    }
                    break;

                case "PEEK":
                    peek();
                    break;

                case "SIZE":
                    size();
                    break;

                case "PRINT":
                    printLine();
                    break;

                case "TICK":
                    if (parts.length < 2) {
                        System.out.println("Usage: TICK <minutes>");
                    } else {
                        tick(parts[1]);
                    }
                    break;

                case "STATS":
                    stats();
                    break;

                case "EXIT":
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Unknown command. Type HELP.");
            }
        }
    }

    static void help() {

        System.out.println("Commands:");
        System.out.println("HELP");
        System.out.println("ARRIVE <name>");
        System.out.println("VIP_ARRIVE <name>");
        System.out.println("SERVE");
        System.out.println("LEAVE <name>");
        System.out.println("PEEK");
        System.out.println("SIZE");
        System.out.println("PRINT");
        System.out.println("TICK <minutes>");
        System.out.println("STATS");
        System.out.println("EXIT");
    }

    static void arrive(String name) {

        if (arrivalTime.containsKey(name)) {
            System.out.println("Name already in system");
            return;
        }

        line.addLast(name);
        arrivalTime.put(name, currentTime);

        System.out.println(name + " arrived at time " + currentTime + ". Line size = " + line.size());
    }

    static void vipArrive(String name) {

        if (arrivalTime.containsKey(name)) {
            System.out.println("Name already in system");
            return;
        }

        line.addFirst(name);
        arrivalTime.put(name, currentTime);

        System.out.println("VIP " + name + " arrived at time " + currentTime + " (front). Line size = " + line.size());
    }

    static void serve() {

        if (line.isEmpty()) {
            System.out.println("No one to serve.");
            return;
        }

        String name = line.removeFirst();
        int arrival = arrivalTime.get(name);

        int wait = currentTime - arrival;

        servedCount++;
        totalWait += wait;

        arrivalTime.remove(name);

        System.out.println("Served: " + name + " (waited " + wait + " min).");
    }

    static void leave(String name) {

        if (!line.removeFirstOccurrence(name)) {
            System.out.println("Not found");
            return;
        }

        arrivalTime.remove(name);

        System.out.println(name + " left the line voluntarily. Line size = " + line.size());
    }

    static void peek() {

        if (line.isEmpty()) {
            System.out.println("Line is empty.");
            return;
        }

        System.out.println("Next: " + line.peekFirst());
    }

    static void size() {
        System.out.println("Size: " + line.size());
    }

    static void printLine() {
        System.out.println("Line (front -> back): " + line);
    }

    static void tick(String minutesStr) {

        try {

            int minutes = Integer.parseInt(minutesStr);

            if (minutes < 0) {
                System.out.println("Minutes must be non-negative.");
                return;
            }

            currentTime += minutes;

            System.out.println("Time advanced by " + minutes + " minutes. Current time = " + currentTime);

        } catch (Exception e) {
            System.out.println("Invalid number.");
        }
    }

    static void stats() {

        if (servedCount == 0) {
            System.out.println("Served count = 0, Avg wait = 0.00 min.");
            return;
        }

        double avg = (double) totalWait / servedCount;

        System.out.printf("Served count = %d, Avg wait = %.2f min.%n", servedCount, avg);
    }

    static void timingExperiment() {

        int N = 10000;
        long totalTime = 0;

        System.out.println("Timing Experiment: Adding 10,000 students to queue");

        for (int run = 1; run <= 5; run++) {

            ArrayDeque<String> testQueue = new ArrayDeque<>();

            long start = System.nanoTime();

            for (int i = 0; i < N; i++) {
                testQueue.addLast("Student" + i);
            }

            long end = System.nanoTime();

            long time = end - start;

            totalTime += time;

            System.out.println("Run " + run + ": " + time + " ns");
        }

        long avg = totalTime / 5;

        System.out.println("Average time: " + avg + " ns\n");
    }
}