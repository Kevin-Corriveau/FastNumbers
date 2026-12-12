package benchmarks;

import java.io.FileWriter;
import java.io.IOException;

public class ResultsTelemetry {
    
    private static final FileWriter writer;

    static {
        try {
            writer = new FileWriter("Benchmarks.txt");
        } catch (IOException e) {
            throw new ExceptionInInitializerError("Failed to create benchmark writer");
        }
    }

    private static void write(String message) {
        try {
            writer.write(message);
        } catch (IOException e) {
            System.err.println("Results Telemetry: Failed to write message!");
        }
    }

    public static void initTest(String name) {
        write(name);
    }


    public static void flush() {
        try {
            writer.flush();
        } catch (IOException e) {
            System.err.println("Results Telemetry: Failed to flush message!");
        }
    }

}
