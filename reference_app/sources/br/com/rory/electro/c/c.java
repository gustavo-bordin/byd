package br.com.rory.electro.c;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.util.HashMap;
import java.util.Map;

public class c {
    public static boolean a;
    private static Map<String, Object> b = new HashMap();

    static {
        NativeLoader.classesInit0(145);
    }

    public static native Object a(Context context, String str);

    public static native void a(Context context, String str, short s, String str2);

    public static native byte[] a(short s);

    public static native byte[] a(byte[] bArr, byte[] bArr2);
}
