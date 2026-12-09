package c.d.a.a.c;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public long f2247a;

    /* renamed from: b, reason: collision with root package name */
    public long f2248b;

    /* renamed from: c, reason: collision with root package name */
    public TimeInterpolator f2249c;
    public int d;
    public int e;

    public h(long j, long j2) {
        this.f2247a = 0L;
        this.f2248b = 300L;
        this.f2249c = null;
        this.d = 0;
        this.e = 1;
        this.f2247a = j;
        this.f2248b = j2;
    }

    public h(long j, long j2, TimeInterpolator timeInterpolator) {
        this.f2247a = 0L;
        this.f2248b = 300L;
        this.f2249c = null;
        this.d = 0;
        this.e = 1;
        this.f2247a = j;
        this.f2248b = j2;
        this.f2249c = timeInterpolator;
    }

    public void a(Animator animator) {
        animator.setStartDelay(this.f2247a);
        animator.setDuration(this.f2248b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.d);
            valueAnimator.setRepeatMode(this.e);
        }
    }

    public TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f2249c;
        return timeInterpolator != null ? timeInterpolator : a.f2235b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f2247a == hVar.f2247a && this.f2248b == hVar.f2248b && this.d == hVar.d && this.e == hVar.e) {
            return b().getClass().equals(hVar.b().getClass());
        }
        return false;
    }

    public int hashCode() {
        long j = this.f2247a;
        long j2 = this.f2248b;
        return ((((b().getClass().hashCode() + (((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31)) * 31) + this.d) * 31) + this.e;
    }

    public String toString() {
        return '\n' + h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f2247a + " duration: " + this.f2248b + " interpolator: " + b().getClass() + " repeatCount: " + this.d + " repeatMode: " + this.e + "}\n";
    }
}
