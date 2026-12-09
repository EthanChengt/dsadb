package c.b.a.n;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import c.b.a.i;
import c.b.a.n.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class e implements c {

    /* renamed from: b, reason: collision with root package name */
    public final Context f1677b;

    /* renamed from: c, reason: collision with root package name */
    public final c.a f1678c;
    public boolean d;
    public boolean e;
    public final BroadcastReceiver f = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            e eVar = e.this;
            boolean z = eVar.d;
            eVar.d = eVar.l(context);
            if (z != e.this.d) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    StringBuilder e = c.a.a.a.a.e("connectivity changed, isConnected: ");
                    e.append(e.this.d);
                    Log.d("ConnectivityMonitor", e.toString());
                }
                e eVar2 = e.this;
                c.a aVar = eVar2.f1678c;
                boolean z2 = eVar2.d;
                i.b bVar = (i.b) aVar;
                Objects.requireNonNull(bVar);
                if (z2) {
                    synchronized (c.b.a.i.this) {
                        r rVar = bVar.f1272a;
                        Iterator it = ((ArrayList) c.b.a.s.j.e(rVar.f1686a)).iterator();
                        while (it.hasNext()) {
                            c.b.a.q.c cVar = (c.b.a.q.c) it.next();
                            if (!cVar.i() && !cVar.j()) {
                                cVar.clear();
                                if (rVar.f1688c) {
                                    rVar.f1687b.add(cVar);
                                } else {
                                    cVar.f();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public e(Context context, c.a aVar) {
        this.f1677b = context.getApplicationContext();
        this.f1678c = aVar;
    }

    @Override // c.b.a.n.m
    public void e() {
        if (this.e) {
            this.f1677b.unregisterReceiver(this.f);
            this.e = false;
        }
    }

    @Override // c.b.a.n.m
    public void i() {
        if (this.e) {
            return;
        }
        this.d = l(this.f1677b);
        try {
            this.f1677b.registerReceiver(this.f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.e = true;
        } catch (SecurityException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register", e);
            }
        }
    }

    @Override // c.b.a.n.m
    public void k() {
    }

    @SuppressLint({"MissingPermission"})
    public boolean l(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        Objects.requireNonNull(connectivityManager, "Argument must not be null");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
            }
            return true;
        }
    }
}
