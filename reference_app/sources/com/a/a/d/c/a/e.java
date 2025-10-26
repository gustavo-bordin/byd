package com.a.a.d.c.a;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.a.a.d.c.c;
import com.a.a.d.c.d;
import com.a.a.d.c.l;
import com.a.a.d.c.m;
import com.a.a.d.c.q;

public class e extends q<ParcelFileDescriptor> implements b<Uri> {

    public static class a implements m<Uri, ParcelFileDescriptor> {
        public l<Uri, ParcelFileDescriptor> a(Context context, c cVar) {
            return new e(context, cVar.a(d.class, ParcelFileDescriptor.class));
        }

        public void a() {
        }
    }

    public e(Context context, l<d, ParcelFileDescriptor> lVar) {
        super(context, lVar);
    }

    /* access modifiers changed from: protected */
    public com.a.a.d.a.c<ParcelFileDescriptor> a(Context context, Uri uri) {
        return new com.a.a.d.a.e(context, uri);
    }

    /* access modifiers changed from: protected */
    public com.a.a.d.a.c<ParcelFileDescriptor> a(Context context, String str) {
        return new com.a.a.d.a.d(context.getApplicationContext().getAssets(), str);
    }
}
