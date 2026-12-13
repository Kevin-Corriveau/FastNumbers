package benchmarks;

import java.math.BigInteger;
import java.util.function.Function;
import java.util.function.IntFunction;

import numbers.NativeInteger;
import tests.TestCases;

public class Benchmarks {
    
    public static void run() {
        ResultsTelemetry.initSection("Cold");
        baseline();
        nativeNums();

        ResultsTelemetry.initSection("Hot");
        baseline();
        nativeNums();

        ResultsTelemetry.flush();
    }

    private static <T> T[] createNums(Function<String, T> numFromString, IntFunction<T[]> arrayGen) {
        return (T[]) TestCases.value
            .stream()
            .map(numFromString)
            .toArray(arrayGen);
    }

    private static <T> void printNums(T[] nums) {
        for(int i = 0; i < nums.length; i++)
            nums[i].toString();
    }

    private static void baseline() {
        BigInteger number = new BigInteger("123456789123456789");
        ResultsTelemetry.initTest("Baseline (Java Implementation)");

        BigInteger[] numbers = createNums(BigInteger::new, BigInteger[]::new);
        ResultsTelemetry.reportResult("create numbers (from decimal string)", numbers.length);

        printNums(numbers);
        ResultsTelemetry.reportResult("print numbers (toString)", numbers.length);
        numbers = createNums(BigInteger::new, BigInteger[]::new);
        ResultsTelemetry.startTiming();

        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].add(number);
        ResultsTelemetry.reportResult("add numbers", numbers.length);    
        numbers = createNums(BigInteger::new, BigInteger[]::new);
        ResultsTelemetry.startTiming();

        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].subtract(number);
        ResultsTelemetry.reportResult("substract numbers", numbers.length);
        numbers = createNums(BigInteger::new, BigInteger[]::new);
        ResultsTelemetry.startTiming();

        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].multiply(number);
        ResultsTelemetry.reportResult("multiply numbers", numbers.length);
        numbers = createNums(BigInteger::new, BigInteger[]::new);
        ResultsTelemetry.startTiming();

        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].divide(number);
        ResultsTelemetry.reportResult("divide numbers", numbers.length);

        ResultsTelemetry.finishTest();
    }

    private static void nativeNums() {
        NativeInteger number = NativeInteger.fromDecimal("123456789123456789");
        ResultsTelemetry.initTest("Native Integer (GNU gmp)");

        NativeInteger[] numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        ResultsTelemetry.reportResult("create numbers (from decimal string)", numbers.length);

        printNums(numbers);
        ResultsTelemetry.reportResult("print numbers (toString)", numbers.length);

        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        ResultsTelemetry.reportResult("close numbers", numbers.length);
        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        ResultsTelemetry.startTiming();

        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].add(number); // mem leak
        ResultsTelemetry.reportResult("add numbers", numbers.length);
        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        ResultsTelemetry.startTiming();
        
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].sub(number);
        ResultsTelemetry.reportResult("substract numbers", numbers.length);
        for(int i = 0; i < numbers.length; i++) numbers[i].close(); 
        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        ResultsTelemetry.startTiming();
        
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].mul(number);
        ResultsTelemetry.reportResult("multiply numbers", numbers.length);
        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        ResultsTelemetry.startTiming();
        
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].div(number);
        ResultsTelemetry.reportResult("divide numbers", numbers.length);
        for(int i = 0; i < numbers.length; i++) numbers[i].close();

        ResultsTelemetry.finishTest();
        number.close();
    }

}
