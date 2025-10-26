package com.a.a.d.d.d;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.a.a.b.a;
import com.a.a.b.d;
import com.a.a.d.b.a.c;
import com.a.a.d.e;
import com.a.a.j.h;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

public class i implements e<InputStream, b> {
    private static final b a = new b();
    private static final a b = new a();
    private final Context c;
    private final b d;
    private final c e;
    private final a f;
    private final a g;

    static class a {
        private final Queue<com.a.a.b.a> a = h.a(0);

        a() {
        }

        public synchronized com.a.a.b.a a(a.C0007a aVar) {
            com.a.a.b.a poll;
            poll = this.a.poll();
            if (poll == null) {
                poll = new com.a.a.b.a(aVar);
            }
            return poll;
        }

        public synchronized void a(com.a.a.b.a aVar) {
            aVar.g();
            this.a.offer(aVar);
        }
    }

    static class b {
        private final Queue<d> a = h.a(0);

        b() {
        }

        public synchronized d a(byte[] bArr) {
            d poll;
            poll = this.a.poll();
            if (poll == null) {
                poll = new d();
            }
            return poll.a(bArr);
        }

        public synchronized void a(d dVar) {
            dVar.a();
            this.a.offer(dVar);
        }
    }

    public i(Context context, c cVar) {
        this(context, cVar, a, b);
    }

    i(Context context, c cVar, b bVar, a aVar) {
        this.c = context.getApplicationContext();
        this.e = cVar;
        this.f = aVar;
        this.g = new a(cVar);
        this.d = bVar;
    }

    private Bitmap a(com.a.a.b.a aVar, com.a.a.b.c cVar, byte[] bArr) {
        aVar.a(cVar, bArr);
        aVar.a();
        return aVar.f();
    }

    private d a(byte[] bArr, int i, int i2, d dVar, com.a.a.b.a aVar) {
        Bitmap a2;
        com.a.a.b.c b2 = dVar.b();
        if (b2.a() <= 0 || b2.b() != 0 || (a2 = a(aVar, b2, bArr)) == null) {
            return null;
        }
        return new d(new b(this.c, this.g, this.e, com.a.a.d.d.d.b(), i, i2, b2, bArr, a2));
    }

    private static byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            byteArrayOutputStream.flush();
        } catch (IOException e2) {
            Log.w("GifResourceDecoder", "Error reading data from stream", e2);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public d a(InputStream inputStream, int i, int i2) {
        byte[] a2 = a(inputStream);
        d a3 = this.d.a(a2);
        com.a.a.b.a a4 = this.f.a((a.C0007a) this.g);
        try {
            return a(a2, i, i2, a3, a4);
        } finally {
            this.d.a(a3);
            this.f.a(a4);
        }
    }

    public String a() {
        return "";
    }
}
