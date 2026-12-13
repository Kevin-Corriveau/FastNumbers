import benchmarks.Benchmarks;
import numbers.BigNumber;
import tests.Tests;

public class Main {
    
    public static void main(String[] args) throws Exception {
        // Benchmarks.run();
        Tests.run();
    }

    private static void errorsWithBigNumber() {
        System.out.println(new BigNumber("5").optimizedSub(new BigNumber("-3")));
        System.out.println(new BigNumber("-9223372036854775808").isGreaterThan(new BigNumber("-9223372036854775809")));
    }

}
