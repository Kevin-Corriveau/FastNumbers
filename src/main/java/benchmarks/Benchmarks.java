package benchmarks;

import java.math.BigInteger;
import java.util.List;
import java.util.function.Function;
import java.util.function.IntFunction;

import numbers.NativeInteger;

public class Benchmarks {
    
    public static void run() {
        Tester.initSection("Cold");
        baseline();
        nativeNums();

        Tester.initSection("Hot");
        baseline();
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
            nums[i].toString();
    }

    private static void baseline() {
        BigInteger number = new BigInteger("123456789123456789");
        Tester.initTest("Baseline (Java Implementation)");

        BigInteger[] numbers = createNums(BigInteger::new, BigInteger[]::new);
        Tester.reportResult("create numbers (from decimal string)", numbers.length);

        printNums(numbers);
        Tester.reportResult("print numbers (toString)", numbers.length);
        numbers = createNums(BigInteger::new, BigInteger[]::new);
        Tester.startTiming();

        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].add(number);
        Tester.reportResult("add numbers", numbers.length);    
        numbers = createNums(BigInteger::new, BigInteger[]::new);
        Tester.startTiming();

        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].subtract(number);
        Tester.reportResult("substract numbers", numbers.length);
        numbers = createNums(BigInteger::new, BigInteger[]::new);
        Tester.startTiming();

        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].multiply(number);
        Tester.reportResult("multiply numbers", numbers.length);
        numbers = createNums(BigInteger::new, BigInteger[]::new);
        Tester.startTiming();

        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].divide(number);
        Tester.reportResult("divide numbers", numbers.length);

        Tester.finishTest();
    }

    private static void nativeNums() {
        NativeInteger number = NativeInteger.fromDecimal("123456789123456789");
        Tester.initTest("Native Integer (GNU gmp)");

        NativeInteger[] numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        Tester.reportResult("create numbers (from decimal string)", numbers.length);

        printNums(numbers);
        Tester.reportResult("print numbers (toString)", numbers.length);

        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        Tester.reportResult("close numbers", numbers.length);
        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        Tester.startTiming();

        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].add(number);
        Tester.reportResult("add numbers", numbers.length);
        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        Tester.startTiming();
        
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].sub(number);
        Tester.reportResult("substract numbers", numbers.length);
        for(int i = 0; i < numbers.length; i++) numbers[i].close(); 
        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        Tester.startTiming();
        
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].mul(number);
        Tester.reportResult("multiply numbers", numbers.length);
        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);
        Tester.startTiming();
        
        for(int i = 0; i < numbers.length; i++)
            numbers[i] = numbers[i].div(number);
        Tester.reportResult("divide numbers", numbers.length);
        for(int i = 0; i < numbers.length; i++) numbers[i].close();

        Tester.finishTest();
        number.close();
    }

}
