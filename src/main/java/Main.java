import benchmarks.ResultsTelemetry;

public class Main {
    
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, world");
        ResultsTelemetry.initTest("add");
        ResultsTelemetry.flush();
    }

}
