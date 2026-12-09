package b.m.b;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* loaded from: classes.dex */
public class j extends AnimationSet implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f951b;

    /* renamed from: c, reason: collision with root package name */
    public final View f952c;
    public boolean d;
    public boolean e;
    public boolean f;

    public j(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f = true;
        this.f951b = viewGroup;
        this.f952c = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public boolean getTransformation(long j, Transformation transformation) {
        this.f = true;
        if (this.d) {
            return !this.e;
        }
        if (!super.getTransformation(j, transformation)) {
            this.d = true;
            b.h.j.k.a(this.f951b, this);
        }
        return true;
    }

    @Override // android.view.animation.Animation
    public boolean getTransformation(long j, Transformation transformation, float f) {
        this.f = true;
        if (this.d) {
            return !this.e;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.d = true;
            b.h.j.k.a(this.f951b, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.d || !this.f) {
            this.f951b.endViewTransition(this.f952c);
            this.e = true;
        } else {
            this.f = false;
            this.f951b.post(this);
        }
    }
}
