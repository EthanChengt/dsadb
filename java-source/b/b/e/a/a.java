package b.b.e.a;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import b.b.e.a.b;
import b.b.e.a.d;
import b.e.i;

@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
public class a extends b.b.e.a.d implements b.h.d.k.a {
    public c q;
    public g r;
    public int s;
    public int t;
    public boolean u;

    public static class b extends g {

        /* renamed from: a, reason: collision with root package name */
        public final Animatable f360a;

        public b(Animatable animatable) {
            super(null);
            this.f360a = animatable;
        }

        @Override // b.b.e.a.a.g
        public void c() {
            this.f360a.start();
        }

        @Override // b.b.e.a.a.g
        public void d() {
            this.f360a.stop();
        }
    }

    public static class c extends d.a {
        public b.e.e<Long> K;
        public i<Integer> L;

        public c(c cVar, a aVar, Resources resources) {
            super(cVar, aVar, resources);
            i<Integer> iVar;
            if (cVar != null) {
                this.K = cVar.K;
                iVar = cVar.L;
            } else {
                this.K = new b.e.e<>();
                iVar = new i<>(10);
            }
            this.L = iVar;
        }

        public static long h(int i, int i2) {
            return i2 | (i << 32);
        }

        @Override // b.b.e.a.d.a, b.b.e.a.b.c
        public void e() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        public int i(int i) {
            if (i < 0) {
                return 0;
            }
            return this.L.e(i, 0).intValue();
        }

        @Override // b.b.e.a.d.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // b.b.e.a.d.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    public static class d extends g {

        /* renamed from: a, reason: collision with root package name */
        public final b.x.a.a.b f361a;

        public d(b.x.a.a.b bVar) {
            super(null);
            this.f361a = bVar;
        }

        @Override // b.b.e.a.a.g
        public void c() {
            this.f361a.start();
        }

        @Override // b.b.e.a.a.g
        public void d() {
            this.f361a.stop();
        }
    }

    public static class e extends g {

        /* renamed from: a, reason: collision with root package name */
        public final ObjectAnimator f362a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f363b;

        public e(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super(null);
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            ofInt.setAutoCancel(true);
            ofInt.setDuration(fVar.f366c);
            ofInt.setInterpolator(fVar);
            this.f363b = z2;
            this.f362a = ofInt;
        }

        @Override // b.b.e.a.a.g
        public boolean a() {
            return this.f363b;
        }

        @Override // b.b.e.a.a.g
        public void b() {
            this.f362a.reverse();
        }

        @Override // b.b.e.a.a.g
        public void c() {
            this.f362a.start();
        }

        @Override // b.b.e.a.a.g
        public void d() {
            this.f362a.cancel();
        }
    }

    public static class f implements TimeInterpolator {

        /* renamed from: a, reason: collision with root package name */
        public int[] f364a;

        /* renamed from: b, reason: collision with root package name */
        public int f365b;

        /* renamed from: c, reason: collision with root package name */
        public int f366c;

        public f(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f365b = numberOfFrames;
            int[] iArr = this.f364a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f364a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f364a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f366c = i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.f366c) + 0.5f);
            int i2 = this.f365b;
            int[] iArr = this.f364a;
            int i3 = 0;
            while (i3 < i2 && i >= iArr[i3]) {
                i -= iArr[i3];
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f366c : 0.0f);
        }
    }

    public static abstract class g {
        public g(C0012a c0012a) {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    public a(c cVar, Resources resources) {
        super(null);
        this.s = -1;
        this.t = -1;
        c cVar2 = new c(cVar, this, resources);
        super.e(cVar2);
        this.q = cVar2;
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0213, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(c.a.a.a.a.d(r21, new java.lang.StringBuilder(), ": <transition> tag requires 'fromId' & 'toId' attributes"));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static b.b.e.a.a g(android.content.Context r19, android.content.res.Resources r20, org.xmlpull.v1.XmlPullParser r21, android.util.AttributeSet r22, android.content.res.Resources.Theme r23) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.e.a.a.g(android.content.Context, android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):b.b.e.a.a");
    }

    @Override // b.b.e.a.d, b.b.e.a.b
    public b.c b() {
        return new c(this.q, this, null);
    }

    @Override // b.b.e.a.d, b.b.e.a.b
    public void e(b.c cVar) {
        super.e(cVar);
        if (cVar instanceof c) {
            this.q = (c) cVar;
        }
    }

    @Override // b.b.e.a.d
    /* renamed from: f */
    public d.a b() {
        return new c(this.q, this, null);
    }

    @Override // b.b.e.a.d, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // b.b.e.a.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.r;
        if (gVar != null) {
            gVar.d();
            this.r = null;
            d(this.s);
            this.s = -1;
            this.t = -1;
        }
    }

    @Override // b.b.e.a.d, b.b.e.a.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.u) {
            super.mutate();
            if (this == this) {
                this.q.e();
                this.u = true;
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00eb  */
    @Override // b.b.e.a.d, b.b.e.a.b, android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onStateChange(int[] r19) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.e.a.a.onStateChange(int[]):boolean");
    }

    @Override // b.b.e.a.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        g gVar = this.r;
        if (gVar != null && (visible || z2)) {
            if (z) {
                gVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }
}
