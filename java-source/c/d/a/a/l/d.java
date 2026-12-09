package c.d.a.a.l;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* loaded from: classes.dex */
public interface d {

    public static class b implements TypeEvaluator<e> {

        /* renamed from: b, reason: collision with root package name */
        public static final TypeEvaluator<e> f2291b = new b();

        /* renamed from: a, reason: collision with root package name */
        public final e f2292a = new e(null);

        @Override // android.animation.TypeEvaluator
        public e evaluate(float f, e eVar, e eVar2) {
            e eVar3 = eVar;
            e eVar4 = eVar2;
            e eVar5 = this.f2292a;
            float q = c.d.a.a.a.q(eVar3.f2295a, eVar4.f2295a, f);
            float q2 = c.d.a.a.a.q(eVar3.f2296b, eVar4.f2296b, f);
            float q3 = c.d.a.a.a.q(eVar3.f2297c, eVar4.f2297c, f);
            eVar5.f2295a = q;
            eVar5.f2296b = q2;
            eVar5.f2297c = q3;
            return this.f2292a;
        }
    }

    public static class c extends Property<d, e> {

        /* renamed from: a, reason: collision with root package name */
        public static final Property<d, e> f2293a = new c("circularReveal");

        public c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        public e get(d dVar) {
            return dVar.getRevealInfo();
        }

        @Override // android.util.Property
        public void set(d dVar, e eVar) {
            dVar.setRevealInfo(eVar);
        }
    }

    /* renamed from: c.d.a.a.l.d$d, reason: collision with other inner class name */
    public static class C0081d extends Property<d, Integer> {

        /* renamed from: a, reason: collision with root package name */
        public static final Property<d, Integer> f2294a = new C0081d("circularRevealScrimColor");

        public C0081d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        public Integer get(d dVar) {
            return Integer.valueOf(dVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public void set(d dVar, Integer num) {
            dVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public float f2295a;

        /* renamed from: b, reason: collision with root package name */
        public float f2296b;

        /* renamed from: c, reason: collision with root package name */
        public float f2297c;

        public e() {
        }

        public e(float f, float f2, float f3) {
            this.f2295a = f;
            this.f2296b = f2;
            this.f2297c = f3;
        }

        public e(a aVar) {
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(e eVar);
}
