package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import b.o.d;
import b.o.e;
import b.o.g;
import b.o.h;
import b.u.a;
import b.u.c;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class Recreator implements e {

    /* renamed from: a, reason: collision with root package name */
    public final c f257a;

    public static final class a implements a.b {

        /* renamed from: a, reason: collision with root package name */
        public final Set<String> f258a = new HashSet();

        public a(b.u.a aVar) {
            if (aVar.f1138a.d("androidx.savedstate.Restarter", this) != null) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
        }

        @Override // b.u.a.b
        public Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f258a));
            return bundle;
        }
    }

    public Recreator(c cVar) {
        this.f257a = cVar;
    }

    @Override // b.o.e
    public void d(g gVar, d.a aVar) {
        if (aVar != d.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        ((h) gVar.a()).f1011a.e(this);
        b.u.a d = this.f257a.d();
        if (!d.f1140c) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = d.f1139b;
        Bundle bundle2 = null;
        if (bundle != null) {
            Bundle bundle3 = bundle.getBundle("androidx.savedstate.Restarter");
            d.f1139b.remove("androidx.savedstate.Restarter");
            if (d.f1139b.isEmpty()) {
                d.f1139b = null;
            }
            bundle2 = bundle3;
        }
        if (bundle2 == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundle2.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            try {
                Class<? extends U> asSubclass = Class.forName(next, false, Recreator.class.getClassLoader()).asSubclass(a.InterfaceC0041a.class);
                try {
                    Constructor declaredConstructor = asSubclass.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    try {
                        ((a.InterfaceC0041a) declaredConstructor.newInstance(new Object[0])).a(this.f257a);
                    } catch (Exception e) {
                        throw new RuntimeException(c.a.a.a.a.o("Failed to instantiate ", next), e);
                    }
                } catch (NoSuchMethodException e2) {
                    StringBuilder e3 = c.a.a.a.a.e("Class");
                    e3.append(asSubclass.getSimpleName());
                    e3.append(" must have default constructor in order to be automatically recreated");
                    throw new IllegalStateException(e3.toString(), e2);
                }
            } catch (ClassNotFoundException e4) {
                throw new RuntimeException(c.a.a.a.a.p("Class ", next, " wasn't found"), e4);
            }
        }
    }
}
