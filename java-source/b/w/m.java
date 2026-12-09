package b.w;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public static i f1193a = new b.w.a();

    /* renamed from: b, reason: collision with root package name */
    public static ThreadLocal<WeakReference<b.e.a<ViewGroup, ArrayList<i>>>> f1194b = new ThreadLocal<>();

    /* renamed from: c, reason: collision with root package name */
    public static ArrayList<ViewGroup> f1195c = new ArrayList<>();

    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: b, reason: collision with root package name */
        public i f1196b;

        /* renamed from: c, reason: collision with root package name */
        public ViewGroup f1197c;

        /* renamed from: b.w.m$a$a, reason: collision with other inner class name */
        public class C0045a extends l {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b.e.a f1198a;

            public C0045a(b.e.a aVar) {
                this.f1198a = aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // b.w.i.d
            public void e(i iVar) {
                ((ArrayList) this.f1198a.get(a.this.f1197c)).remove(iVar);
                iVar.v(this);
            }
        }

        public a(i iVar, ViewGroup viewGroup) {
            this.f1196b = iVar;
            this.f1197c = viewGroup;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:11:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x01f4 A[EDGE_INSN: B:126:0x01f4->B:127:0x01f4 BREAK  A[LOOP:1: B:17:0x009a->B:30:0x01ea], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:130:0x01f9  */
        /* JADX WARN: Removed duplicated region for block: B:140:0x021a  */
        /* JADX WARN: Removed duplicated region for block: B:149:0x0247  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onPreDraw() {
            /*
                Method dump skipped, instructions count: 697
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: b.w.m.a.onPreDraw():boolean");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f1197c.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f1197c.removeOnAttachStateChangeListener(this);
            m.f1195c.remove(this.f1197c);
            ArrayList<i> arrayList = m.a().get(this.f1197c);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<i> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().x(this.f1197c);
                }
            }
            this.f1196b.i(true);
        }
    }

    public static b.e.a<ViewGroup, ArrayList<i>> a() {
        b.e.a<ViewGroup, ArrayList<i>> aVar;
        WeakReference<b.e.a<ViewGroup, ArrayList<i>>> weakReference = f1194b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        b.e.a<ViewGroup, ArrayList<i>> aVar2 = new b.e.a<>();
        f1194b.set(new WeakReference<>(aVar2));
        return aVar2;
    }
}
