package com.a.a.d.a;

import android.content.res.AssetManager;
import android.util.Log;
import com.a.a.i;
import java.io.IOException;

public abstract class a<T> implements c<T> {
    private final String a;
    private final AssetManager b;
    private T c;

    public a(AssetManager assetManager, String str) {
        this.b = assetManager;
        this.a = str;
    }

    /* access modifiers changed from: protected */
    public abstract T a(AssetManager assetManager, String str);

    public T a(i iVar) {
        this.c = a(this.b, this.a);
        return this.c;
    }

    public void a() {
        if (this.c != null) {
            try {
                a(this.c);
            } catch (IOException e) {
                if (Log.isLoggable("AssetUriFetcher", 2)) {
                    Log.v("AssetUriFetcher", "Failed to close data", e);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract void a(T t);

    public String b() {
        return this.a;
    }

    public void c() {
    }
}
