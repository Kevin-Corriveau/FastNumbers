import benchmarks.Benchmarks;
import numbers.BigNumber;

public class Main {
    
    public static void main(String[] args) throws Exception {
        Benchmarks.run();
        // errorsWithBigNumber();
    }

    private static void errorsWithBigNumber() {
        System.out.println(new BigNumber("5").optimizedSub(new BigNumber("-3")));
        System.out.println(new BigNumber("-9223372036854775808").isGreaterThan(new BigNumber("-9223372036854775809")));
    }

}
