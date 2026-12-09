package c.b.a.n;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import c.b.a.c;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class p implements Handler.Callback {
    public static final b g = new a();

    /* renamed from: a, reason: collision with root package name */
    public volatile c.b.a.i f1683a;

    /* renamed from: b, reason: collision with root package name */
    public final Map<FragmentManager, o> f1684b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Map<b.m.b.r, s> f1685c = new HashMap();
    public final Handler d;
    public final b e;
    public final k f;

    public class a implements b {
    }

    public interface b {
    }

    public p(b bVar, c.b.a.e eVar) {
        new Bundle();
        this.e = bVar == null ? g : bVar;
        this.d = new Handler(Looper.getMainLooper(), this);
        this.f = (c.b.a.m.w.c.r.h && c.b.a.m.w.c.r.g) ? eVar.f1260a.containsKey(c.d.class) ? new i() : new j() : new g();
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean f(Context context) {
        Activity a2 = a(context);
        return a2 == null || !a2.isFinishing();
    }

    public c.b.a.i b(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (c.b.a.s.j.i() && !(context instanceof Application)) {
            if (context instanceof b.m.b.e) {
                return c((b.m.b.e) context);
            }
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (c.b.a.s.j.h()) {
                    return b(activity.getApplicationContext());
                }
                if (activity instanceof b.m.b.e) {
                    return c((b.m.b.e) activity);
                }
                if (activity.isDestroyed()) {
                    throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
                }
                this.f.a(activity);
                FragmentManager fragmentManager = activity.getFragmentManager();
                boolean f = f(activity);
                o d = d(fragmentManager, null);
                c.b.a.i iVar = d.e;
                if (iVar != null) {
                    return iVar;
                }
                c.b.a.b b2 = c.b.a.b.b(activity);
                b bVar = this.e;
                c.b.a.n.a aVar = d.f1680b;
                q qVar = d.f1681c;
                Objects.requireNonNull((a) bVar);
                c.b.a.i iVar2 = new c.b.a.i(b2, aVar, qVar, activity);
                if (f) {
                    iVar2.i();
                }
                d.e = iVar2;
                return iVar2;
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return b(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f1683a == null) {
            synchronized (this) {
                if (this.f1683a == null) {
                    c.b.a.b b3 = c.b.a.b.b(context.getApplicationContext());
                    b bVar2 = this.e;
                    c.b.a.n.b bVar3 = new c.b.a.n.b();
                    h hVar = new h();
                    Context applicationContext = context.getApplicationContext();
                    Objects.requireNonNull((a) bVar2);
                    this.f1683a = new c.b.a.i(b3, bVar3, hVar, applicationContext);
                }
            }
        }
        return this.f1683a;
    }

    public c.b.a.i c(b.m.b.e eVar) {
        if (c.b.a.s.j.h()) {
            return b(eVar.getApplicationContext());
        }
        if (eVar.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        this.f.a(eVar);
        return g(eVar, eVar.m(), null, f(eVar));
    }

    public final o d(FragmentManager fragmentManager, Fragment fragment) {
        o oVar = (o) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (oVar == null && (oVar = this.f1684b.get(fragmentManager)) == null) {
            oVar = new o();
            oVar.g = fragment;
            if (fragment != null && fragment.getActivity() != null) {
                oVar.a(fragment.getActivity());
            }
            this.f1684b.put(fragmentManager, oVar);
            fragmentManager.beginTransaction().add(oVar, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return oVar;
    }

    public final s e(b.m.b.r rVar, androidx.fragment.app.Fragment fragment) {
        s sVar = (s) rVar.H("com.bumptech.glide.manager");
        if (sVar == null && (sVar = this.f1685c.get(rVar)) == null) {
            sVar = new s();
            sVar.a0 = fragment;
            if (fragment != null && fragment.k() != null) {
                androidx.fragment.app.Fragment fragment2 = fragment;
                while (true) {
                    androidx.fragment.app.Fragment fragment3 = fragment2.v;
                    if (fragment3 == null) {
                        break;
                    }
                    fragment2 = fragment3;
                }
                b.m.b.r rVar2 = fragment2.s;
                if (rVar2 != null) {
                    sVar.H0(fragment.k(), rVar2);
                }
            }
            this.f1685c.put(rVar, sVar);
            b.m.b.a aVar = new b.m.b.a(rVar);
            aVar.e(0, sVar, "com.bumptech.glide.manager", 1);
            aVar.i(true);
            this.d.obtainMessage(2, rVar).sendToTarget();
        }
        return sVar;
    }

    public final c.b.a.i g(Context context, b.m.b.r rVar, androidx.fragment.app.Fragment fragment, boolean z) {
        s e = e(rVar, fragment);
        c.b.a.i iVar = e.Z;
        if (iVar != null) {
            return iVar;
        }
        c.b.a.b b2 = c.b.a.b.b(context);
        b bVar = this.e;
        c.b.a.n.a aVar = e.V;
        q qVar = e.W;
        Objects.requireNonNull((a) bVar);
        c.b.a.i iVar2 = new c.b.a.i(b2, aVar, qVar, context);
        if (z) {
            iVar2.i();
        }
        e.Z = iVar2;
        return iVar2;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Map map;
        Object obj2;
        int i = message.what;
        Object obj3 = null;
        boolean z = true;
        if (i == 1) {
            obj = (FragmentManager) message.obj;
            map = this.f1684b;
        } else {
            if (i != 2) {
                z = false;
                obj2 = null;
                if (z && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                    Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
                }
                return z;
            }
            obj = (b.m.b.r) message.obj;
            map = this.f1685c;
        }
        Object obj4 = obj;
        obj3 = map.remove(obj);
        obj2 = obj4;
        if (z) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z;
    }
}
