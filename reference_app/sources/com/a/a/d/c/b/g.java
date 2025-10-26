package com.a.a.d.c.b;

import android.content.Context;
import android.net.Uri;
import com.a.a.d.a.h;
import com.a.a.d.a.i;
import com.a.a.d.c.c;
import com.a.a.d.c.d;
import com.a.a.d.c.l;
import com.a.a.d.c.m;
import com.a.a.d.c.q;
import java.io.InputStream;

public class g extends q<InputStream> implements d<Uri> {

    public static class a implements m<Uri, InputStream> {
        public l<Uri, InputStream> a(Context context, c cVar) {
            return new g(context, cVar.a(d.class, InputStream.class));
        }

        public void a() {
        }
    }

    public g(Context context, l<d, InputStream> lVar) {
        super(context, lVar);
    }

    /* access modifiers changed from: protected */
    public com.a.a.d.a.c<InputStream> a(Context context, Uri uri) {
        return new i(context, uri);
    }

    /* access modifiers changed from: protected */
    public com.a.a.d.a.c<InputStream> a(Context context, String str) {
        return new h(context.getApplicationContext().getAssets(), str);
    }
}
