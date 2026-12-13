package numbers;

import java.io.Closeable;
import java.io.File;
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
    
    static {
        try {
            Linker linker = Linker.nativeLinker();
            SymbolLookup gmp = SymbolLookup.libraryLookup(Path.of("lib/libgmp-10.dll").toAbsolutePath(), Arena.global());

            init = linker.downcallHandle(gmp.findOrThrow("__gmpz_init"), FunctionDescriptor.ofVoid(ValueLayout.ADDRESS));
            clear = linker.downcallHandle(gmp.findOrThrow("__gmpz_clear"), FunctionDescriptor.ofVoid(ValueLayout.ADDRESS));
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
