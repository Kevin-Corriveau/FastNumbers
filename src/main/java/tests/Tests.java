package tests;

import java.math.BigInteger;
import java.util.function.Function;
import java.util.function.IntFunction;

import numbers.NativeInteger;

public class Tests {
    
    public static void run() {
        validateNativeInteger();
    }

    private static <T> T[] createNums(Function<String, T> numFromString, IntFunction<T[]> arrayGen) {
        return (T[]) TestCases.value
            .stream()
            .map(numFromString)
            .toArray(arrayGen);
    }

    private static void validateEqual(Object[] first, Object[] second) {
        for(int i = 0; i < first.length; i++) {
            if(first[i].toString().equals(second[i].toString()))
                continue;

            System.err.printf("Test: the two given numbers don't match!\n%s\n\n%s\n\n", first.toString(), second.toString());
        }
    }

    private static void validateNativeInteger() {
        BigInteger baselineNumber = new BigInteger("123456789123456789");
        NativeInteger number = NativeInteger.fromDecimal("123456789123456789");

        BigInteger[] baseline = createNums(BigInteger::new, BigInteger[]::new);
        NativeInteger[] numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);

        validateEqual(baseline, numbers);

        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        baseline = createNums(BigInteger::new, BigInteger[]::new);
        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);

        for(int i = 0; i < numbers.length; i++) {
            baseline[i] = baseline[i].add(baselineNumber);
            numbers[i] = numbers[i].add(number); // mem leak
        }
    
        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        baseline = createNums(BigInteger::new, BigInteger[]::new);
        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);

        for(int i = 0; i < numbers.length; i++) {
            baseline[i] = baseline[i].subtract(baselineNumber);
            numbers[i] = numbers[i].sub(number);
        }

        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        baseline = createNums(BigInteger::new, BigInteger[]::new);
        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);

        for(int i = 0; i < numbers.length; i++) {
            baseline[i] = baseline[i].multiply(baselineNumber);
            numbers[i] = numbers[i].mul(number);
        }

        for(int i = 0; i < numbers.length; i++) numbers[i].close();
        baseline = createNums(BigInteger::new, BigInteger[]::new);
        numbers = createNums(NativeInteger::fromDecimal, NativeInteger[]::new);

        for(int i = 0; i < numbers.length; i++) {
            baseline[i] = baseline[i].divide(baselineNumber);
            numbers[i] = numbers[i].div(number);
        }

        for(int i = 0; i < numbers.length; i++) numbers[i].close();
    }

}
