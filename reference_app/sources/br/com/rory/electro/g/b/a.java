package br.com.rory.electro.g.b;

import br.com.rory.electro.g.b.b;
import com.rory.electro.p000native.NativeLoader;
import java.io.Closeable;

public class a implements Closeable {
    private br.com.rory.electro.g.a.a a;

    /* renamed from: br.com.rory.electro.g.b.a$a  reason: collision with other inner class name */
    public static class C0004a<T> {
        public final byte a;
        public final T b;

        public C0004a(byte b2, T t) {
            this.a = b2;
            this.b = t;
        }
    }

    static {
        NativeLoader.classesInit0(243);
    }

    public a(br.com.rory.electro.g.a.a aVar) {
        this.a = aVar;
        c();
    }

    private native void c();

    public native long a(long j, String str, String str2);

    public native long a(String str);

    public native C0004a<Object> a(long j, long j2, long j3, long j4, b.a... aVarArr);

    public native C0004a<Object> a(long j, long j2, long j3, b.a... aVarArr);

    public native C0004a<Object> a(long j, String str, String str2, String str3, long j2, b.a... aVarArr);

    public native C0004a<Object> a(String str, String str2, String str3, long j, b.a... aVarArr);

    public native String a(long j);

    public native String a(long j, long j2);

    public native void a();

    public native long b(String str);

    public native void b();

    public native void close();
}
