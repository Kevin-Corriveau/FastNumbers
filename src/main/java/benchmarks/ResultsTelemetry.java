package benchmarks;

import java.io.FileWriter;
import java.io.IOException;

public class ResultsTelemetry {
    
    private static final FileWriter writer;

    private static long lastTimestamp = 0;

    static {
        try {
            writer = new FileWriter("Benchmarks.txt");
        } catch (IOException e) {
            throw new ExceptionInInitializerError("Failed to create benchmark writer");
        }
    }

    private static void updateTimestamp() {
        lastTimestamp = System.nanoTime();
    }

    private static void write(String format, Object... args) {
        try {
            writer.write(String.format(format, args));
        } catch (IOException e) {
            System.err.println("Results Telemetry: Failed to write message!");
        }
    }

    public static void initSection(String name) {
        write("********** %s **********\n\n", name);
    }

    public static void initTest(String name) {
        write("Benchmarking %s\n", name);
        updateTimestamp();
    }

    public static void startTiming() {
        updateTimestamp();
    }

    public static void reportResult(String test, int iterations) {
        long elapsedTime = System.nanoTime() - lastTimestamp;
        write("\n\t%s:\n\t\telapsed: %d nano\n\t\titerations: %d\n\t\taverage time: %d nano\n", test, elapsedTime, iterations, elapsedTime / iterations);
        updateTimestamp();
    }

    public static void finishTest() {
        write("\n\n");
    }

    public static void flush() {
        try {
            writer.flush();
        } catch (IOException e) {
            System.err.println("Results Telemetry: Failed to flush message!");
        }
    }

}
