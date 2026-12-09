package c.d.a.a.x;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import java.util.Objects;

/* loaded from: classes.dex */
public class j {
    public static final c m = new h(0.5f);

    /* renamed from: a, reason: collision with root package name */
    public d f2436a;

    /* renamed from: b, reason: collision with root package name */
    public d f2437b;

    /* renamed from: c, reason: collision with root package name */
    public d f2438c;
    public d d;
    public c e;
    public c f;
    public c g;
    public c h;
    public f i;
    public f j;
    public f k;
    public f l;

    public j() {
        this.f2436a = new i();
        this.f2437b = new i();
        this.f2438c = new i();
        this.d = new i();
        this.e = new c.d.a.a.x.a(0.0f);
        this.f = new c.d.a.a.x.a(0.0f);
        this.g = new c.d.a.a.x.a(0.0f);
        this.h = new c.d.a.a.x.a(0.0f);
        this.i = new f();
        this.j = new f();
        this.k = new f();
        this.l = new f();
    }

    public static b a(Context context, int i, int i2, c cVar) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, c.d.a.a.b.w);
        try {
            int i3 = obtainStyledAttributes.getInt(0, 0);
            int i4 = obtainStyledAttributes.getInt(3, i3);
            int i5 = obtainStyledAttributes.getInt(4, i3);
            int i6 = obtainStyledAttributes.getInt(2, i3);
            int i7 = obtainStyledAttributes.getInt(1, i3);
            c c2 = c(obtainStyledAttributes, 5, cVar);
            c c3 = c(obtainStyledAttributes, 8, c2);
            c c4 = c(obtainStyledAttributes, 9, c2);
            c c5 = c(obtainStyledAttributes, 7, c2);
            c c6 = c(obtainStyledAttributes, 6, c2);
            b bVar = new b();
            d c7 = c.d.a.a.a.c(i4);
            bVar.f2439a = c7;
            b.b(c7);
            bVar.e = c3;
            d c8 = c.d.a.a.a.c(i5);
            bVar.f2440b = c8;
            b.b(c8);
            bVar.f = c4;
            d c9 = c.d.a.a.a.c(i6);
            bVar.f2441c = c9;
            b.b(c9);
            bVar.g = c5;
            d c10 = c.d.a.a.a.c(i7);
            bVar.d = c10;
            b.b(c10);
            bVar.h = c6;
            return bVar;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static b b(Context context, AttributeSet attributeSet, int i, int i2, c cVar) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.d.a.a.b.q, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, cVar);
    }

    public static c c(TypedArray typedArray, int i, c cVar) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue == null) {
            return cVar;
        }
        int i2 = peekValue.type;
        return i2 == 5 ? new c.d.a.a.x.a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics())) : i2 == 6 ? new h(peekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public boolean d(RectF rectF) {
        boolean z = this.l.getClass().equals(f.class) && this.j.getClass().equals(f.class) && this.i.getClass().equals(f.class) && this.k.getClass().equals(f.class);
        float a2 = this.e.a(rectF);
        return z && ((this.f.a(rectF) > a2 ? 1 : (this.f.a(rectF) == a2 ? 0 : -1)) == 0 && (this.h.a(rectF) > a2 ? 1 : (this.h.a(rectF) == a2 ? 0 : -1)) == 0 && (this.g.a(rectF) > a2 ? 1 : (this.g.a(rectF) == a2 ? 0 : -1)) == 0) && ((this.f2437b instanceof i) && (this.f2436a instanceof i) && (this.f2438c instanceof i) && (this.d instanceof i));
    }

    public j e(float f) {
        b bVar = new b(this);
        bVar.e = new c.d.a.a.x.a(f);
        bVar.f = new c.d.a.a.x.a(f);
        bVar.g = new c.d.a.a.x.a(f);
        bVar.h = new c.d.a.a.x.a(f);
        return bVar.a();
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public d f2439a;

        /* renamed from: b, reason: collision with root package name */
        public d f2440b;

        /* renamed from: c, reason: collision with root package name */
        public d f2441c;
        public d d;
        public c e;
        public c f;
        public c g;
        public c h;
        public f i;
        public f j;
        public f k;
        public f l;

        public b() {
            this.f2439a = new i();
            this.f2440b = new i();
            this.f2441c = new i();
            this.d = new i();
            this.e = new c.d.a.a.x.a(0.0f);
            this.f = new c.d.a.a.x.a(0.0f);
            this.g = new c.d.a.a.x.a(0.0f);
            this.h = new c.d.a.a.x.a(0.0f);
            this.i = new f();
            this.j = new f();
            this.k = new f();
            this.l = new f();
        }

        public static float b(d dVar) {
            Object obj;
            if (dVar instanceof i) {
                obj = (i) dVar;
            } else {
                if (!(dVar instanceof e)) {
                    return -1.0f;
                }
                obj = (e) dVar;
            }
            Objects.requireNonNull(obj);
            return -1.0f;
        }

        public j a() {
            return new j(this, null);
        }

        public b c(float f) {
            this.h = new c.d.a.a.x.a(f);
            return this;
        }

        public b d(float f) {
            this.g = new c.d.a.a.x.a(f);
            return this;
        }

        public b e(float f) {
            this.e = new c.d.a.a.x.a(f);
            return this;
        }

        public b f(float f) {
            this.f = new c.d.a.a.x.a(f);
            return this;
        }

        public b(j jVar) {
            this.f2439a = new i();
            this.f2440b = new i();
            this.f2441c = new i();
            this.d = new i();
            this.e = new c.d.a.a.x.a(0.0f);
            this.f = new c.d.a.a.x.a(0.0f);
            this.g = new c.d.a.a.x.a(0.0f);
            this.h = new c.d.a.a.x.a(0.0f);
            this.i = new f();
            this.j = new f();
            this.k = new f();
            this.l = new f();
            this.f2439a = jVar.f2436a;
            this.f2440b = jVar.f2437b;
            this.f2441c = jVar.f2438c;
            this.d = jVar.d;
            this.e = jVar.e;
            this.f = jVar.f;
            this.g = jVar.g;
            this.h = jVar.h;
            this.i = jVar.i;
            this.j = jVar.j;
            this.k = jVar.k;
            this.l = jVar.l;
        }
    }

    public j(b bVar, a aVar) {
        this.f2436a = bVar.f2439a;
        this.f2437b = bVar.f2440b;
        this.f2438c = bVar.f2441c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
    }
}
