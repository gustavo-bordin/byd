package com.a.a.d.d.a;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import com.a.a.d.a;
import com.a.a.d.b.a.c;
import com.a.a.d.d.a.l;
import com.a.a.j.h;
import java.io.IOException;
import java.io.InputStream;
import java.util.EnumSet;
import java.util.Queue;
import java.util.Set;

public abstract class f implements a<InputStream> {
    public static final f a = new f() {
        /* access modifiers changed from: protected */
        public int a(int i, int i2, int i3, int i4) {
            return Math.min(i2 / i4, i / i3);
        }

        public String a() {
            return "AT_LEAST.com.bumptech.glide.load.data.bitmap";
        }
    };
    public static final f b = new f() {
        /* access modifiers changed from: protected */
        public int a(int i, int i2, int i3, int i4) {
            int ceil = (int) Math.ceil((double) Math.max(((float) i2) / ((float) i4), ((float) i) / ((float) i3)));
            int i5 = 1;
            int max = Math.max(1, Integer.highestOneBit(ceil));
            if (max >= ceil) {
                i5 = 0;
            }
            return max << i5;
        }

        public String a() {
            return "AT_MOST.com.bumptech.glide.load.data.bitmap";
        }
    };
    public static final f c = new f() {
        /* access modifiers changed from: protected */
        public int a(int i, int i2, int i3, int i4) {
            return 0;
        }

        public String a() {
            return "NONE.com.bumptech.glide.load.data.bitmap";
        }
    };
    private static final Set<l.a> d = EnumSet.of(l.a.JPEG, l.a.PNG_A, l.a.PNG);
    private static final Queue<BitmapFactory.Options> e = h.a(0);

    private int a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == Integer.MIN_VALUE) {
            i5 = i3;
        }
        if (i4 == Integer.MIN_VALUE) {
            i4 = i2;
        }
        int a2 = (i == 90 || i == 270) ? a(i3, i2, i4, i5) : a(i2, i3, i4, i5);
        return Math.max(1, a2 == 0 ? 0 : Integer.highestOneBit(a2));
    }

    private static Bitmap.Config a(InputStream inputStream, a aVar) {
        if (aVar == a.ALWAYS_ARGB_8888 || aVar == a.PREFER_ARGB_8888 || Build.VERSION.SDK_INT == 16) {
            return Bitmap.Config.ARGB_8888;
        }
        boolean z = false;
        inputStream.mark(1024);
        try {
            boolean a2 = new l(inputStream).a();
            try {
                inputStream.reset();
            } catch (IOException e2) {
                if (Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Cannot reset the input stream", e2);
                }
            }
            z = a2;
        } catch (IOException e3) {
            if (Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Cannot determine whether the image has alpha or not from header for format " + aVar, e3);
            }
            try {
                inputStream.reset();
            } catch (IOException e4) {
                if (Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Cannot reset the input stream", e4);
                }
            }
        } catch (Throwable th) {
            try {
                inputStream.reset();
            } catch (IOException e5) {
                if (Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Cannot reset the input stream", e5);
                }
            }
            throw th;
        }
        return z ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
    }

    private Bitmap a(com.a.a.j.f fVar, o oVar, BitmapFactory.Options options, c cVar, int i, int i2, int i3, a aVar) {
        Bitmap.Config a2 = a((InputStream) fVar, aVar);
        options.inSampleSize = i3;
        options.inPreferredConfig = a2;
        if ((options.inSampleSize == 1 || 19 <= Build.VERSION.SDK_INT) && a((InputStream) fVar)) {
            double d2 = (double) i3;
            a(options, cVar.b((int) Math.ceil(((double) i) / d2), (int) Math.ceil(((double) i2) / d2), a2));
        }
        return b(fVar, oVar, options);
    }

    private static void a(BitmapFactory.Options options) {
        b(options);
        synchronized (e) {
            e.offer(options);
        }
    }

    @TargetApi(11)
    private static void a(BitmapFactory.Options options, Bitmap bitmap) {
        if (11 <= Build.VERSION.SDK_INT) {
            options.inBitmap = bitmap;
        }
    }

    private static boolean a(InputStream inputStream) {
        if (19 <= Build.VERSION.SDK_INT) {
            return true;
        }
        inputStream.mark(1024);
        try {
            boolean contains = d.contains(new l(inputStream).b());
            try {
                inputStream.reset();
                return contains;
            } catch (IOException e2) {
                if (Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Cannot reset the input stream", e2);
                }
                return contains;
            }
        } catch (IOException e3) {
            if (Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Cannot determine the image type from header", e3);
            }
            try {
                inputStream.reset();
                return false;
            } catch (IOException e4) {
                if (!Log.isLoggable("Downsampler", 5)) {
                    return false;
                }
                Log.w("Downsampler", "Cannot reset the input stream", e4);
                return false;
            }
        } catch (Throwable th) {
            try {
                inputStream.reset();
            } catch (IOException e5) {
                if (Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Cannot reset the input stream", e5);
                }
            }
            throw th;
        }
    }

    private static Bitmap b(com.a.a.j.f fVar, o oVar, BitmapFactory.Options options) {
        if (options.inJustDecodeBounds) {
            fVar.mark(5242880);
        } else {
            oVar.a();
        }
        Bitmap decodeStream = BitmapFactory.decodeStream(fVar, (Rect) null, options);
        try {
            if (options.inJustDecodeBounds) {
                fVar.reset();
                return decodeStream;
            }
        } catch (IOException e2) {
            if (Log.isLoggable("Downsampler", 6)) {
                Log.e("Downsampler", "Exception loading inDecodeBounds=" + options.inJustDecodeBounds + " sample=" + options.inSampleSize, e2);
            }
        }
        return decodeStream;
    }

    @TargetApi(11)
    private static synchronized BitmapFactory.Options b() {
        BitmapFactory.Options poll;
        synchronized (f.class) {
            synchronized (e) {
                poll = e.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                b(poll);
            }
        }
        return poll;
    }

    @TargetApi(11)
    private static void b(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        if (11 <= Build.VERSION.SDK_INT) {
            options.inBitmap = null;
            options.inMutable = true;
        }
    }

    /* access modifiers changed from: protected */
    public abstract int a(int i, int i2, int i3, int i4);

    public Bitmap a(InputStream inputStream, c cVar, int i, int i2, a aVar) {
        Throwable th;
        BitmapFactory.Options options;
        int i3;
        Throwable th2;
        c cVar2 = cVar;
        com.a.a.j.a a2 = com.a.a.j.a.a();
        byte[] b2 = a2.b();
        byte[] b3 = a2.b();
        BitmapFactory.Options b4 = b();
        o oVar = new o(inputStream, b3);
        com.a.a.j.c a3 = com.a.a.j.c.a(oVar);
        com.a.a.j.f fVar = new com.a.a.j.f(a3);
        try {
            a3.mark(5242880);
            try {
                int c2 = new l(a3).c();
                try {
                    a3.reset();
                } catch (IOException e2) {
                    if (Log.isLoggable("Downsampler", 5)) {
                        Log.w("Downsampler", "Cannot reset the input stream", e2);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    options = b4;
                    a2.a(b2);
                    a2.a(b3);
                    a3.b();
                    a(options);
                    throw th;
                }
                i3 = c2;
            } catch (IOException e3) {
                IOException iOException = e3;
                if (Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Cannot determine the image orientation from header", iOException);
                }
                a3.reset();
                i3 = 0;
            } catch (Throwable th4) {
                th2 = th4;
                options = b4;
                a3.reset();
                throw th2;
            }
        } catch (IOException e4) {
            if (Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Cannot reset the input stream", e4);
            }
        } catch (Throwable th5) {
            th = th5;
            options = b4;
            th = th;
            a2.a(b2);
            a2.a(b3);
            a3.b();
            a(options);
            throw th;
        }
        b4.inTempStorage = b2;
        int[] a4 = a(fVar, oVar, b4);
        int i4 = a4[0];
        int i5 = a4[1];
        BitmapFactory.Options options2 = b4;
        BitmapFactory.Options options3 = b4;
        int i6 = i3;
        try {
            Bitmap a5 = a(fVar, oVar, options2, cVar2, i4, i5, a(r.a(i3), i4, i5, i, i2), aVar);
            IOException a6 = a3.a();
            if (a6 != null) {
                try {
                    throw new RuntimeException(a6);
                } catch (Throwable th6) {
                    th = th6;
                    options = options3;
                    a2.a(b2);
                    a2.a(b3);
                    a3.b();
                    a(options);
                    throw th;
                }
            } else {
                Bitmap bitmap = null;
                if (a5 != null) {
                    bitmap = r.a(a5, cVar2, i6);
                    if (!a5.equals(bitmap) && !cVar2.a(a5)) {
                        a5.recycle();
                    }
                }
                a2.a(b2);
                a2.a(b3);
                a3.b();
                a(options3);
                return bitmap;
            }
        } catch (Throwable th7) {
            th = th7;
            options = options3;
            th = th;
            a2.a(b2);
            a2.a(b3);
            a3.b();
            a(options);
            throw th;
        }
    }

    public int[] a(com.a.a.j.f fVar, o oVar, BitmapFactory.Options options) {
        options.inJustDecodeBounds = true;
        b(fVar, oVar, options);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }
}
