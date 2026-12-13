package benchmarks;

import java.math.BigInteger;
import java.util.List;
import java.util.function.Function;
import java.util.function.IntFunction;

import numbers.BigNumber;
import numbers.NativeInteger;

public class Benchmarks {
    
    public static void run() {
        baseline();
        bigNumber();
        nativeNums();
        Tester.flush();
    }

    private static <T> T[] createNums(Function<String, T> numFromString, IntFunction<T[]> arrayGen) {
        return (T[]) List.of(
            "1000000000000000000000000",
            "9999999999",
            "-1000000000000000000000000",
            "-10000000000000000000000000000000000000",
            "0",
            "-1",
            "18446744073709551617", // 2^64 + 1
            "18446744073709551616", // 2^64
            "18446744073709551615" // 2^64 - 1
        )
            .stream()
            .map(numFromString)
            .toArray(arrayGen);
    }

    private static <T> void printNums(T[] nums) {
        // for(int i = 0; i < nums.length; i++)
        //     System.out.println(nums[i].toString());

        // System.out.print("\n\n");
    }

    private static void baseline() {
        BigInteger number = new BigInteger("123456789123456789");
        Tester.initTest("Baseline (Java Implementation)");

        BigInteger[] numbers = createNums(BigInteger::new, BigInteger[]::new);
        Tester.reportResult("create numbers (from decimal string)", numbers.length);

        printNums(numbers);
        Tester.reportResult("print numbers (system out)", numbers.length);

        numbers = createNums(BigInteger::new, BigInteger[]::new);
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].add(number);
        printNums(numbers);
        Tester.reportResult("add numbers", numbers.length);    

        numbers = createNums(BigInteger::new, BigInteger[]::new);
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].subtract(number);
        printNums(numbers);
        Tester.reportResult("substract numbers", numbers.length);

        numbers = createNums(BigInteger::new, BigInteger[]::new);
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].multiply(number);
        printNums(numbers);
        Tester.reportResult("multiply numbers", numbers.length);

        numbers = createNums(BigInteger::new, BigInteger[]::new);
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].divide(number);
        printNums(numbers);
        Tester.reportResult("divide numbers", numbers.length);

        Tester.finishTest();
    }

    private static void bigNumber() {
        BigNumber number = new BigNumber("123456789123456789");
        Tester.initTest("Big Number (Old Implementation)");

        BigNumber[] numbers = createNums(BigNumber::new, BigNumber[]::new);
        Tester.reportResult("create numbers (from decimal string)", numbers.length);

        printNums(numbers);
        Tester.reportResult("print numbers (system out)", numbers.length);

        numbers = createNums(BigNumber::new, BigNumber[]::new);
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].optimizedAdd(number);
        printNums(numbers);
        Tester.reportResult("add numbers", numbers.length);    

        numbers = createNums(BigNumber::new, BigNumber[]::new);
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].optimizedSub(number);
        printNums(numbers);
        Tester.reportResult("substract numbers", numbers.length);

        numbers = createNums(BigNumber::new, BigNumber[]::new);
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].multiplyBy2();
        printNums(numbers);
        Tester.reportResult("multiply by 2", numbers.length);

        numbers = createNums(BigNumber::new, BigNumber[]::new);
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].isAbsolutelyGreaterThan(number) ? numbers[i] : number;
        printNums(numbers);
        Tester.reportResult("absolute comparison", numbers.length);

        Tester.finishTest();
    }

    private static void nativeNums() {
        NativeInteger number = NativeInteger.fromDecimal("123456789123456789");
        Tester.initTest("Native Integer (GNU gmp)");

        NativeInteger[] numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        Tester.reportResult("create numbers (from decimal string)", numbers.length);

        printNums(numbers);
        Tester.reportResult("print numbers (system out)", numbers.length);

        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].add(number);
        printNums(numbers);
        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        Tester.reportResult("add numbers", numbers.length);    

        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].sub(number);
        printNums(numbers);
        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        Tester.reportResult("substract numbers", numbers.length);

        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].mul(number);
        printNums(numbers);
        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        Tester.reportResult("multiply numbers", numbers.length);

        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].div(number);
        printNums(numbers);
        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        Tester.reportResult("divide numbers", numbers.length);

        Tester.finishTest();
    }

}
