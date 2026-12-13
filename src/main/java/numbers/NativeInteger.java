package numbers;

import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.MemoryLayout;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.SymbolLookup;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;
import java.nio.file.Path;

public class NativeInteger implements AutoCloseable {

    private static final MemoryLayout layout = MemoryLayout.structLayout(ValueLayout.JAVA_INT, ValueLayout.JAVA_INT, ValueLayout.ADDRESS);

    private static final MethodHandle init;
    private static final MethodHandle clear;
    private static final MethodHandle sizeInBase;
    private static final MethodHandle fromString;
    private static final MethodHandle toString;
    private static final MethodHandle add;
    private static final MethodHandle sub;
    private static final MethodHandle mul;
    private static final MethodHandle div;
    
    static {
        try {
            Linker linker = Linker.nativeLinker();
            SymbolLookup gmp = SymbolLookup.libraryLookup(Path.of("lib/libgmp-10.dll").toAbsolutePath(), Arena.global());

            init = linker.downcallHandle(gmp.findOrThrow("__gmpz_init"), FunctionDescriptor.ofVoid(ValueLayout.ADDRESS));
            clear = linker.downcallHandle(gmp.findOrThrow("__gmpz_clear"), FunctionDescriptor.ofVoid(ValueLayout.ADDRESS));
            sizeInBase = linker.downcallHandle(gmp.findOrThrow("__gmpz_sizeinbase"), FunctionDescriptor.of(ValueLayout.JAVA_LONG, ValueLayout.ADDRESS, ValueLayout.JAVA_INT));
            fromString = linker.downcallHandle(gmp.findOrThrow("__gmpz_set_str"), FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_INT));
            toString = linker.downcallHandle(gmp.findOrThrow("__gmpz_get_str"), FunctionDescriptor.of(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_INT, ValueLayout.ADDRESS));
            add = linker.downcallHandle(gmp.findOrThrow("__gmpz_add"), FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
            sub = linker.downcallHandle(gmp.findOrThrow("__gmpz_sub"), FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
            mul = linker.downcallHandle(gmp.findOrThrow("__gmpz_mul"), FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
            div = linker.downcallHandle(gmp.findOrThrow("__gmpz_cdiv_q"), FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
        }
        catch (Exception e) {
            e.printStackTrace();
            throw new ExceptionInInitializerError("Failed to load C libraries with fmm!");
        }
    }

    private final Arena arena;
    private final MemorySegment ptr;

    public NativeInteger() {
        try {
            arena = Arena.ofConfined();
            ptr = arena.allocate(layout);
            init.invokeExact(ptr);
        }
        catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

    public static NativeInteger fromDecimal(String decimals) {
        NativeInteger num = new NativeInteger();
        try (Arena tmp = Arena.ofConfined()) {
            int res = (int) fromString.invokeExact(num.ptr, tmp.allocateFrom(decimals), 10);
            if(res != 0) {
                num.close();
                throw new NumberFormatException();
            }
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
        return num;
    }

    public NativeInteger add(NativeInteger other) {
        NativeInteger ret = new NativeInteger();

        try {
            add.invokeExact(ret.ptr, this.ptr, other.ptr);
        } catch (Throwable t) {
            ret.close();
            throw new RuntimeException(t);
        }
        return ret;
    }

    public NativeInteger sub(NativeInteger other) {
        NativeInteger ret = new NativeInteger();

        try {
            sub.invokeExact(ret.ptr, this.ptr, other.ptr);
        } catch (Throwable t) {
            ret.close();
            throw new RuntimeException(t);
        }
        return ret;
    }

    public NativeInteger mul(NativeInteger other) {
        NativeInteger ret = new NativeInteger();

        try {
            mul.invokeExact(ret.ptr, this.ptr, other.ptr);
        } catch (Throwable t) {
            ret.close();
            throw new RuntimeException(t);
        }
        return ret;
    }

    public NativeInteger div(NativeInteger other) {
        NativeInteger ret = new NativeInteger();

        try {
            div.invokeExact(ret.ptr, this.ptr, other.ptr);
        } catch (Throwable t) {
            ret.close();
            throw new RuntimeException(t);
        }
        return ret;
    }

    public String toDecimal() {
        try(Arena tmp = Arena.ofConfined()) {
            long size = (long) sizeInBase.invokeExact(ptr, 10);
            MemorySegment buf = tmp.allocate(size + 2);
            MemorySegment unused = (MemorySegment) toString.invokeExact(buf, 10, ptr);
            return buf.getString(0);
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

    @Override
    public String toString() {
        return toDecimal();
    }

    @Override
    public void close() {
        try {
            clear.invokeExact(ptr);
        }
        catch (Throwable t) {
            throw new RuntimeException(t);
        }
        finally {
            arena.close();
        }
    }

}
