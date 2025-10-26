package com.a.a.e;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.a.a.e.c;

class e implements c {
    private final Context a;
    /* access modifiers changed from: private */
    public final c.a b;
    /* access modifiers changed from: private */
    public boolean c;
    private boolean d;
    private final BroadcastReceiver e = new BroadcastReceiver() {
        public void onReceive(Context context, Intent intent) {
            boolean a2 = e.this.c;
            boolean unused = e.this.c = e.this.a(context);
            if (a2 != e.this.c) {
                e.this.b.a(e.this.c);
            }
        }
    };

    public e(Context context, c.a aVar) {
        this.a = context.getApplicationContext();
        this.b = aVar;
    }

    private void a() {
        if (!this.d) {
            this.c = a(this.a);
            this.a.registerReceiver(this.e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.d = true;
        }
    }

    /* access modifiers changed from: private */
    public boolean a(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    private void b() {
        if (this.d) {
            this.a.unregisterReceiver(this.e);
            this.d = false;
        }
    }

    public void d() {
        a();
    }

    public void e() {
        b();
    }

    public void f() {
    }
}
