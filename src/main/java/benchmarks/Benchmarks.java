package benchmarks;

public class Benchmarks {
    
    public static void run() {
        baseline();
        Tester.flush();
    }


    public static void baseline() {
        Tester.initTest("Baseline (Existing implementation)");

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        Tester.reportResult("sleep", 100);

        Tester.finishTest();
    }

}
