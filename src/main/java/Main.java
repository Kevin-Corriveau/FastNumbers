import benchmarks.Benchmarks;
import numbers.NativeInteger;

public class Main {
    
    public static void main(String[] args) throws Exception {
        Benchmarks.run();
        NativeInteger num = new NativeInteger();
        NativeInteger num2 = new NativeInteger();

        num.close();
    }

}
