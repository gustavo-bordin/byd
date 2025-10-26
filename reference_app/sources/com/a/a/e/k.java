package com.a.a.e;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.util.Log;
import com.a.a.j;
import com.a.a.j.h;
import java.util.HashMap;
import java.util.Map;

public class k implements Handler.Callback {
    private static final k c = new k();
    final Map<FragmentManager, j> a = new HashMap();
    final Map<android.support.v4.app.FragmentManager, n> b = new HashMap();
    private volatile j d;
    private final Handler e = new Handler(Looper.getMainLooper(), this);

    k() {
    }

    public static k a() {
        return c;
    }

    private j b(Context context) {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    this.d = new j(context.getApplicationContext(), new b(), new f());
                }
            }
        }
        return this.d;
    }

    @TargetApi(17)
    private static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    /* access modifiers changed from: package-private */
    @TargetApi(17)
    public j a(FragmentManager fragmentManager) {
        j jVar = (j) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = this.a.get(fragmentManager);
        if (jVar2 != null) {
            return jVar2;
        }
        j jVar3 = new j();
        this.a.put(fragmentManager, jVar3);
        fragmentManager.beginTransaction().add(jVar3, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.e.obtainMessage(1, fragmentManager).sendToTarget();
        return jVar3;
    }

    /* access modifiers changed from: package-private */
    public n a(android.support.v4.app.FragmentManager fragmentManager) {
        n nVar = (n) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = this.b.get(fragmentManager);
        if (nVar2 != null) {
            return nVar2;
        }
        n nVar3 = new n();
        this.b.put(fragmentManager, nVar3);
        fragmentManager.beginTransaction().add((Fragment) nVar3, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.e.obtainMessage(2, fragmentManager).sendToTarget();
        return nVar3;
    }

    @TargetApi(11)
    public j a(Activity activity) {
        if (h.c() || Build.VERSION.SDK_INT < 11) {
            return a(activity.getApplicationContext());
        }
        b(activity);
        return a((Context) activity, activity.getFragmentManager());
    }

    public j a(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (h.b() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return a((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                return a((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                return a(((ContextWrapper) context).getBaseContext());
            }
        }
        return b(context);
    }

    /* access modifiers changed from: package-private */
    @TargetApi(11)
    public j a(Context context, FragmentManager fragmentManager) {
        j a2 = a(fragmentManager);
        j b2 = a2.b();
        if (b2 != null) {
            return b2;
        }
        j jVar = new j(context, a2.a(), a2.c());
        a2.a(jVar);
        return jVar;
    }

    /* access modifiers changed from: package-private */
    public j a(Context context, android.support.v4.app.FragmentManager fragmentManager) {
        n a2 = a(fragmentManager);
        j b2 = a2.b();
        if (b2 != null) {
            return b2;
        }
        j jVar = new j(context, a2.a(), a2.c());
        a2.a(jVar);
        return jVar;
    }

    public j a(FragmentActivity fragmentActivity) {
        if (h.c()) {
            return a(fragmentActivity.getApplicationContext());
        }
        b((Activity) fragmentActivity);
        return a((Context) fragmentActivity, fragmentActivity.getSupportFragmentManager());
    }

    public boolean handleMessage(Message message) {
        Object obj;
        Map map;
        Object obj2 = null;
        boolean z = true;
        switch (message.what) {
            case 1:
                obj2 = (FragmentManager) message.obj;
                map = this.a;
                break;
            case 2:
                obj2 = (android.support.v4.app.FragmentManager) message.obj;
                map = this.b;
                break;
            default:
                z = false;
                obj = null;
                break;
        }
        obj = map.remove(obj2);
        if (z && obj == null && Log.isLoggable("RMRetriever", 5)) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z;
    }
}
