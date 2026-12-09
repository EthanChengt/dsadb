package b.w;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class q {

    /* renamed from: b, reason: collision with root package name */
    public View f1206b;

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f1205a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList<i> f1207c = new ArrayList<>();

    @Deprecated
    public q() {
    }

    public q(View view) {
        this.f1206b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f1206b == qVar.f1206b && this.f1205a.equals(qVar.f1205a);
    }

    public int hashCode() {
        return this.f1205a.hashCode() + (this.f1206b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("TransitionValues@");
        e.append(Integer.toHexString(hashCode()));
        e.append(":\n");
        String o = c.a.a.a.a.o(e.toString() + "    view = " + this.f1206b + "\n", "    values:");
        for (String str : this.f1205a.keySet()) {
            o = o + "    " + str + ": " + this.f1205a.get(str) + "\n";
        }
        return o;
    }
}
