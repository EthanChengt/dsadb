package b.w;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import b.m.b.m0;
import b.w.i;
import b.w.m;
import com.didjdk.adbhelper.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public class d extends m0 {

    public class a extends i.c {
        public a(d dVar, Rect rect) {
        }
    }

    public class b implements i.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f1177a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f1178b;

        public b(d dVar, View view, ArrayList arrayList) {
            this.f1177a = view;
            this.f1178b = arrayList;
        }

        @Override // b.w.i.d
        public void a(i iVar) {
        }

        @Override // b.w.i.d
        public void b(i iVar) {
        }

        @Override // b.w.i.d
        public void c(i iVar) {
        }

        @Override // b.w.i.d
        public void d(i iVar) {
        }

        @Override // b.w.i.d
        public void e(i iVar) {
            iVar.v(this);
            this.f1177a.setVisibility(8);
            int size = this.f1178b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f1178b.get(i)).setVisibility(0);
            }
        }
    }

    public class c extends l {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f1179a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f1180b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f1181c;
        public final /* synthetic */ ArrayList d;
        public final /* synthetic */ Object e;
        public final /* synthetic */ ArrayList f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f1179a = obj;
            this.f1180b = arrayList;
            this.f1181c = obj2;
            this.d = arrayList2;
            this.e = obj3;
            this.f = arrayList3;
        }

        @Override // b.w.l, b.w.i.d
        public void c(i iVar) {
            Object obj = this.f1179a;
            if (obj != null) {
                d.this.n(obj, this.f1180b, null);
            }
            Object obj2 = this.f1181c;
            if (obj2 != null) {
                d.this.n(obj2, this.d, null);
            }
            Object obj3 = this.e;
            if (obj3 != null) {
                d.this.n(obj3, this.f, null);
            }
        }

        @Override // b.w.i.d
        public void e(i iVar) {
            iVar.v(this);
        }
    }

    /* renamed from: b.w.d$d, reason: collision with other inner class name */
    public class C0044d extends i.c {
        public C0044d(d dVar, Rect rect) {
        }
    }

    public static boolean w(i iVar) {
        return (m0.k(iVar.f) && m0.k(null) && m0.k(null)) ? false : true;
    }

    @Override // b.m.b.m0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((i) obj).b(view);
        }
    }

    @Override // b.m.b.m0
    public void b(Object obj, ArrayList<View> arrayList) {
        i iVar = (i) obj;
        if (iVar == null) {
            return;
        }
        int i = 0;
        if (iVar instanceof o) {
            o oVar = (o) iVar;
            int size = oVar.y.size();
            while (i < size) {
                b(oVar.I(i), arrayList);
                i++;
            }
            return;
        }
        if (w(iVar) || !m0.k(iVar.g)) {
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            iVar.b(arrayList.get(i));
            i++;
        }
    }

    @Override // b.m.b.m0
    public void c(ViewGroup viewGroup, Object obj) {
        i iVar = (i) obj;
        if (m.f1195c.contains(viewGroup)) {
            return;
        }
        WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
        if (viewGroup.isLaidOut()) {
            m.f1195c.add(viewGroup);
            i clone = iVar.clone();
            ArrayList<i> orDefault = m.a().getOrDefault(viewGroup, null);
            if (orDefault != null && orDefault.size() > 0) {
                Iterator<i> it = orDefault.iterator();
                while (it.hasNext()) {
                    it.next().u(viewGroup);
                }
            }
            if (clone != null) {
                clone.h(viewGroup, true);
            }
            if (((h) viewGroup.getTag(R.id.pj)) != null) {
                throw null;
            }
            viewGroup.setTag(R.id.pj, null);
            if (clone != null) {
                m.a aVar = new m.a(clone, viewGroup);
                viewGroup.addOnAttachStateChangeListener(aVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
            }
        }
    }

    @Override // b.m.b.m0
    public boolean e(Object obj) {
        return obj instanceof i;
    }

    @Override // b.m.b.m0
    public Object g(Object obj) {
        if (obj != null) {
            return ((i) obj).clone();
        }
        return null;
    }

    @Override // b.m.b.m0
    public Object l(Object obj, Object obj2, Object obj3) {
        o oVar = new o();
        if (obj != null) {
            oVar.H((i) obj);
        }
        if (obj2 != null) {
            oVar.H((i) obj2);
        }
        if (obj3 != null) {
            oVar.H((i) obj3);
        }
        return oVar;
    }

    @Override // b.m.b.m0
    public void m(Object obj, View view) {
        if (obj != null) {
            ((i) obj).w(view);
        }
    }

    @Override // b.m.b.m0
    public void n(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        i iVar = (i) obj;
        int i = 0;
        if (iVar instanceof o) {
            o oVar = (o) iVar;
            int size = oVar.y.size();
            while (i < size) {
                n(oVar.I(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (w(iVar)) {
            return;
        }
        ArrayList<View> arrayList3 = iVar.g;
        if (arrayList3.size() != arrayList.size() || !arrayList3.containsAll(arrayList)) {
            return;
        }
        int size2 = arrayList2 == null ? 0 : arrayList2.size();
        while (i < size2) {
            iVar.b(arrayList2.get(i));
            i++;
        }
        int size3 = arrayList.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                return;
            } else {
                iVar.w(arrayList.get(size3));
            }
        }
    }

    @Override // b.m.b.m0
    public void o(Object obj, View view, ArrayList<View> arrayList) {
        ((i) obj).a(new b(this, view, arrayList));
    }

    @Override // b.m.b.m0
    public void p(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((i) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // b.m.b.m0
    public void q(Object obj, Rect rect) {
        if (obj != null) {
            ((i) obj).A(new C0044d(this, rect));
        }
    }

    @Override // b.m.b.m0
    public void r(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            j(view, rect);
            ((i) obj).A(new a(this, rect));
        }
    }

    @Override // b.m.b.m0
    public void t(Object obj, View view, ArrayList<View> arrayList) {
        o oVar = (o) obj;
        ArrayList<View> arrayList2 = oVar.g;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            m0.d(arrayList2, arrayList.get(i));
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(oVar, arrayList);
    }

    @Override // b.m.b.m0
    public void u(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        o oVar = (o) obj;
        if (oVar != null) {
            oVar.g.clear();
            oVar.g.addAll(arrayList2);
            n(oVar, arrayList, arrayList2);
        }
    }

    @Override // b.m.b.m0
    public Object v(Object obj) {
        if (obj == null) {
            return null;
        }
        o oVar = new o();
        oVar.H((i) obj);
        return oVar;
    }
}
