package com.a.a.d.d.d;

import android.graphics.Bitmap;
import android.util.Log;
import com.a.a.b.a;
import com.a.a.b.d;
import com.a.a.d.b.a.c;
import com.a.a.d.b.l;
import com.a.a.d.f;
import com.a.a.d.g;
import java.io.IOException;
import java.io.OutputStream;

public class j implements f<b> {
    private static final a a = new a();
    private final a.C0007a b;
    private final c c;
    private final a d;

    static class a {
        a() {
        }

        public com.a.a.b.a a(a.C0007a aVar) {
            return new com.a.a.b.a(aVar);
        }

        public d a() {
            return new d();
        }

        public l<Bitmap> a(Bitmap bitmap, c cVar) {
            return new com.a.a.d.d.a.c(bitmap, cVar);
        }

        public com.a.a.c.a b() {
            return new com.a.a.c.a();
        }
    }

    public j(c cVar) {
        this(cVar, a);
    }

    j(c cVar, a aVar) {
        this.c = cVar;
        this.b = new a(cVar);
        this.d = aVar;
    }

    private com.a.a.b.a a(byte[] bArr) {
        d a2 = this.d.a();
        a2.a(bArr);
        com.a.a.b.c b2 = a2.b();
        com.a.a.b.a a3 = this.d.a(this.b);
        a3.a(b2, bArr);
        a3.a();
        return a3;
    }

    private l<Bitmap> a(Bitmap bitmap, g<Bitmap> gVar, b bVar) {
        l a2 = this.d.a(bitmap, this.c);
        l<Bitmap> a3 = gVar.a(a2, bVar.getIntrinsicWidth(), bVar.getIntrinsicHeight());
        if (!a2.equals(a3)) {
            a2.d();
        }
        return a3;
    }

    private boolean a(byte[] bArr, OutputStream outputStream) {
        try {
            outputStream.write(bArr);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("GifEncoder", 3)) {
                return false;
            }
            Log.d("GifEncoder", "Failed to write data to output stream in GifResourceEncoder", e);
            return false;
        }
    }

    public String a() {
        return "";
    }

    /* JADX INFO: finally extract failed */
    public boolean a(l<b> lVar, OutputStream outputStream) {
        long a2 = com.a.a.j.d.a();
        b b2 = lVar.b();
        g<Bitmap> c2 = b2.c();
        if (c2 instanceof com.a.a.d.d.d) {
            return a(b2.d(), outputStream);
        }
        com.a.a.b.a a3 = a(b2.d());
        com.a.a.c.a b3 = this.d.b();
        if (!b3.a(outputStream)) {
            return false;
        }
        int i = 0;
        while (i < a3.c()) {
            l<Bitmap> a4 = a(a3.f(), c2, b2);
            try {
                if (!b3.a(a4.b())) {
                    a4.d();
                    return false;
                }
                b3.a(a3.a(a3.d()));
                a3.a();
                a4.d();
                i++;
            } catch (Throwable th) {
                a4.d();
                throw th;
            }
        }
        boolean a5 = b3.a();
        if (Log.isLoggable("GifEncoder", 2)) {
            Log.v("GifEncoder", "Encoded gif with " + a3.c() + " frames and " + b2.d().length + " bytes in " + com.a.a.j.d.a(a2) + " ms");
        }
        return a5;
    }
}
