package numbers;

import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.SymbolLookup;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;

public class NativeInteger {

    private static final MethodHandle strlen;
    
    static {
        try {
            // size_t strlen(const char *str);
            MemorySegment strlenMemorySegment = Linker.nativeLinker().defaultLookup().find("strlen").orElseThrow();

            FunctionDescriptor descriptor = FunctionDescriptor.of(ValueLayout.JAVA_LONG, ValueLayout.ADDRESS);
            strlen = Linker.nativeLinker().downcallHandle(strlenMemorySegment, descriptor);
        }
        catch (Exception e) {
            throw new ExceptionInInitializerError("");
        }
    }

}
