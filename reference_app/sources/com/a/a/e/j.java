package com.a.a.e;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import java.util.HashSet;

@TargetApi(11)
public class j extends Fragment {
    private final a a;
    private final l b;
    private com.a.a.j c;
    private final HashSet<j> d;
    private j e;

    private class a implements l {
        private a() {
        }
    }

    public j() {
        this(new a());
    }

    @SuppressLint({"ValidFragment"})
    j(a aVar) {
        this.b = new a();
        this.d = new HashSet<>();
        this.a = aVar;
    }

    private void a(j jVar) {
        this.d.add(jVar);
    }

    private void b(j jVar) {
        this.d.remove(jVar);
    }

    /* access modifiers changed from: package-private */
    public a a() {
        return this.a;
    }

    public void a(com.a.a.j jVar) {
        this.c = jVar;
    }

    public com.a.a.j b() {
        return this.c;
    }

    public l c() {
        return this.b;
    }

    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.e = k.a().a(getActivity().getFragmentManager());
            if (this.e != this) {
                this.e.a(this);
            }
        } catch (IllegalStateException e2) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e2);
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.a.c();
    }

    public void onDetach() {
        super.onDetach();
        if (this.e != null) {
            this.e.b(this);
            this.e = null;
        }
    }

    public void onLowMemory() {
        if (this.c != null) {
            this.c.a();
        }
    }

    public void onStart() {
        super.onStart();
        this.a.a();
    }

    public void onStop() {
        super.onStop();
        this.a.b();
    }

    public void onTrimMemory(int i) {
        if (this.c != null) {
            this.c.a(i);
        }
    }
}
