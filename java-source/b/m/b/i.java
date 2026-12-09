package b.m.b;

import android.animation.Animator;
import android.view.animation.Animation;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final Animation f941a;

    /* renamed from: b, reason: collision with root package name */
    public final Animator f942b;

    public i(Animator animator) {
        this.f941a = null;
        this.f942b = animator;
    }

    public i(Animation animation) {
        this.f941a = animation;
        this.f942b = null;
        if (animation == null) {
            throw new IllegalStateException("Animation cannot be null");
        }
    }
}
