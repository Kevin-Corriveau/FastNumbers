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
        // bigNumber(); // too slow
        nativeNums();
        Tester.flush();
    }

    private static final List<String> testCases = List.of(
        "1000000000000000000000000",
        "9999999999",
        "-1000000000000000000000000",
        "-10000000000000000000000000000000000000",
        "0",
        "-1",
        "18446744073709551617", // 2^64 + 1
        "18446744073709551616", // 2^64
        "18446744073709551615", // 2^64 - 1
        "1",
        "2",
        "-2",
        "10",
        "255",
        "65536",
        "2147483647",  // Integer.MAX_VALUE
        "2147483648",  // 2^31
        "-2147483648", // Integer.MIN_VALUE
        "4294967295",  // 2^32 - 1
        "4294967296",  // 2^32
        "9223372036854775807",  // Long.MAX_VALUE
        "9223372036854775808",  // 2^63
        "-9223372036854775808", // Long.MIN_VALUE
        "-9223372036854775809", // Long.MIN_VALUE - 1
        "170141183460469231731687303715884105727", // 2^127 - 1
        "340282366920938463463374607431768211455", // 2^128 - 1
        "340282366920938463463374607431768211456", // 2^128
        "-340282366920938463463374607431768211456", // -2^128
        "6277101735386680763835789423207666416102355444464034512895", // 2^192 - 1
        "6277101735386680763835789423207666416102355444464034512896", // 2^192
        "-6277101735386680763835789423207666416102355444464034512896", // -2^192
        "115792089237316195423570985008687907853269984665640564039457584007913129639935", // 2^256 - 1
        "115792089237316195423570985008687907853269984665640564039457584007913129639936", // 2^256
        "-115792089237316195423570985008687907853269984665640564039457584007913129639936", // -2^256
        "13407807929942597099574024998205846127479365820592393377723561443721764030073546976801874298166903427690031858186486050853753882811946569946433649006084095", // 2^512 - 1
        "13407807929942597099574024998205846127479365820592393377723561443721764030073546976801874298166903427690031858186486050853753882811946569946433649006084096", // 2^512
        "9".repeat(100),
        "-" + "9".repeat(100),
        "1" + "0".repeat(100),
        "1234567890".repeat(10),
        "9".repeat(1_000),
        "-" + "9".repeat(1_000),
        "1" + "0".repeat(1_000),
        "1234567890".repeat(100),
        "9".repeat(10_000),
        "-" + "9".repeat(10_000),
        "1" + "0".repeat(10_000),
        "1234567890".repeat(1_000),
        "3141592653".repeat(20),
        "-" + "3141592653".repeat(20),
        "2718281828".repeat(100),
        "-" + "2718281828".repeat(100),
        "1618033988".repeat(1_000),
        "-" + "1618033988".repeat(1_000),
        "1414213562".repeat(3_000),
        "-" + "1414213562".repeat(3_000)
    );

    private static <T> T[] createNums(Function<String, T> numFromString, IntFunction<T[]> arrayGen) {
        return (T[]) testCases
            .stream()
            .map(numFromString)
            .toArray(arrayGen);
    }

    private static <T> void printNums(T[] nums) {
        for(int i = 0; i < nums.length; i++)
            System.out.println(nums[i].toString());

        System.out.print("\n\n");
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
