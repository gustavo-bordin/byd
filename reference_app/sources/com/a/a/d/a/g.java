package com.a.a.d.a;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.a.a.i;
import java.io.IOException;

public abstract class g<T> implements c<T> {
    private final Uri a;
    private final Context b;
    private T c;

    public g(Context context, Uri uri) {
        this.b = context.getApplicationContext();
        this.a = uri;
    }

    public final T a(i iVar) {
        this.c = b(this.a, this.b.getContentResolver());
        return this.c;
    }

    public void a() {
        if (this.c != null) {
            try {
                a(this.c);
            } catch (IOException e) {
                if (Log.isLoggable("LocalUriFetcher", 2)) {
                    Log.v("LocalUriFetcher", "failed to close data", e);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract void a(T t);

    /* access modifiers changed from: protected */
    public abstract T b(Uri uri, ContentResolver contentResolver);

    public String b() {
        return this.a.toString();
    }

    public void c() {
    }
}
