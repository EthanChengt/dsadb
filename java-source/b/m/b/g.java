package b.m.b;

import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.Fragment;
import b.m.b.h0;
import b.m.b.r;

/* loaded from: classes.dex */
public final class g implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f926a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f927b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0.a f928c;
    public final /* synthetic */ b.h.f.a d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.f927b.i() != null) {
                g.this.f927b.t0(null);
                g gVar = g.this;
                ((r.b) gVar.f928c).a(gVar.f927b, gVar.d);
            }
        }
    }

    public g(ViewGroup viewGroup, Fragment fragment, h0.a aVar, b.h.f.a aVar2) {
        this.f926a = viewGroup;
        this.f927b = fragment;
        this.f928c = aVar;
        this.d = aVar2;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f926a.post(new a());
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
