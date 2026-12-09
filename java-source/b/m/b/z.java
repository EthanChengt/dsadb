package b.m.b;

import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<Fragment> f995a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap<String, y> f996b = new HashMap<>();

    public void a(Fragment fragment) {
        if (this.f995a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f995a) {
            this.f995a.add(fragment);
        }
        fragment.l = true;
    }

    public void b() {
        this.f996b.values().removeAll(Collections.singleton(null));
    }

    public boolean c(String str) {
        return this.f996b.containsKey(str);
    }

    public void d(int i) {
        Iterator<Fragment> it = this.f995a.iterator();
        while (it.hasNext()) {
            y yVar = this.f996b.get(it.next().f);
            if (yVar != null) {
                yVar.f994c = i;
            }
        }
        for (y yVar2 : this.f996b.values()) {
            if (yVar2 != null) {
                yVar2.f994c = i;
            }
        }
    }

    public Fragment e(String str) {
        y yVar = this.f996b.get(str);
        if (yVar != null) {
            return yVar.f993b;
        }
        return null;
    }

    public List<Fragment> f() {
        ArrayList arrayList = new ArrayList();
        Iterator<y> it = this.f996b.values().iterator();
        while (it.hasNext()) {
            y next = it.next();
            arrayList.add(next != null ? next.f993b : null);
        }
        return arrayList;
    }

    public List<Fragment> g() {
        ArrayList arrayList;
        if (this.f995a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f995a) {
            arrayList = new ArrayList(this.f995a);
        }
        return arrayList;
    }

    public void h(Fragment fragment) {
        synchronized (this.f995a) {
            this.f995a.remove(fragment);
        }
        fragment.l = false;
    }
}
