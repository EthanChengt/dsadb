package b.u;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.savedstate.Recreator;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public Bundle f1139b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1140c;
    public Recreator.a d;

    /* renamed from: a, reason: collision with root package name */
    public b.c.a.b.b<String, b> f1138a = new b.c.a.b.b<>();
    public boolean e = true;

    /* renamed from: b.u.a$a, reason: collision with other inner class name */
    public interface InterfaceC0041a {
        void a(c cVar);
    }

    public interface b {
        Bundle a();
    }

    public void a(Class<? extends InterfaceC0041a> cls) {
        if (!this.e) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.d == null) {
            this.d = new Recreator.a(this);
        }
        try {
            cls.getDeclaredConstructor(new Class[0]);
            Recreator.a aVar = this.d;
            aVar.f258a.add(cls.getName());
        } catch (NoSuchMethodException e) {
            StringBuilder e2 = c.a.a.a.a.e("Class");
            e2.append(cls.getSimpleName());
            e2.append(" must have default constructor in order to be automatically recreated");
            throw new IllegalArgumentException(e2.toString(), e);
        }
    }
}
