package com.a.a.d.c.a;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.a.a.d.c.b;
import com.a.a.d.c.c;
import com.a.a.d.c.l;
import com.a.a.d.c.m;
import java.io.File;

public class a extends b<ParcelFileDescriptor> implements b<File> {

    /* renamed from: com.a.a.d.c.a.a$a  reason: collision with other inner class name */
    public static class C0013a implements m<File, ParcelFileDescriptor> {
        public l<File, ParcelFileDescriptor> a(Context context, c cVar) {
            return new a(cVar.a(Uri.class, ParcelFileDescriptor.class));
        }

        public void a() {
        }
    }

    public a(l<Uri, ParcelFileDescriptor> lVar) {
        super(lVar);
    }
}
