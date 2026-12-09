package b.s;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.preference.DialogPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b.s.j;
import com.didjdk.adbhelper.R;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class f extends Fragment implements j.c, j.a, j.b, DialogPreference.a {
    public j W;
    public RecyclerView X;
    public boolean Y;
    public boolean Z;
    public final c V = new c();
    public int a0 = R.layout.dc;
    public Handler b0 = new a();
    public final Runnable c0 = new b();

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            f fVar = f.this;
            PreferenceScreen preferenceScreen = fVar.W.g;
            if (preferenceScreen != null) {
                fVar.X.setAdapter(new g(preferenceScreen));
                preferenceScreen.n();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = f.this.X;
            recyclerView.focusableViewAvailable(recyclerView);
        }
    }

    public class c extends RecyclerView.n {

        /* renamed from: a, reason: collision with root package name */
        public Drawable f1042a;

        /* renamed from: b, reason: collision with root package name */
        public int f1043b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f1044c = true;

        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void d(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            if (g(view, recyclerView)) {
                rect.bottom = this.f1043b;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void f(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            if (this.f1042a == null) {
                return;
            }
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (g(childAt, recyclerView)) {
                    int height = childAt.getHeight() + ((int) childAt.getY());
                    this.f1042a.setBounds(0, height, width, this.f1043b + height);
                    this.f1042a.draw(canvas);
                }
            }
        }

        public final boolean g(View view, RecyclerView recyclerView) {
            RecyclerView.d0 childViewHolder = recyclerView.getChildViewHolder(view);
            boolean z = false;
            if (!((childViewHolder instanceof l) && ((l) childViewHolder).v)) {
                return false;
            }
            boolean z2 = this.f1044c;
            int indexOfChild = recyclerView.indexOfChild(view);
            if (indexOfChild >= recyclerView.getChildCount() - 1) {
                return z2;
            }
            RecyclerView.d0 childViewHolder2 = recyclerView.getChildViewHolder(recyclerView.getChildAt(indexOfChild + 1));
            if ((childViewHolder2 instanceof l) && ((l) childViewHolder2).u) {
                z = true;
            }
            return z;
        }
    }

    public interface d {
        boolean a(f fVar, Preference preference);
    }

    public interface e {
        boolean a(f fVar, Preference preference);
    }

    /* renamed from: b.s.f$f, reason: collision with other inner class name */
    public interface InterfaceC0038f {
        boolean a(f fVar, PreferenceScreen preferenceScreen);
    }

    public abstract void G0(Bundle bundle, String str);

    public RecyclerView H0(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        RecyclerView recyclerView;
        if (k().getPackageManager().hasSystemFeature("android.hardware.type.automotive") && (recyclerView = (RecyclerView) viewGroup.findViewById(R.id.lq)) != null) {
            return recyclerView;
        }
        RecyclerView recyclerView2 = (RecyclerView) layoutInflater.inflate(R.layout.de, viewGroup, false);
        recyclerView2.setLayoutManager(new LinearLayoutManager(k()));
        recyclerView2.setAccessibilityDelegateCompat(new k(recyclerView2));
        return recyclerView2;
    }

    @Override // androidx.fragment.app.Fragment
    public void L(Bundle bundle) {
        super.L(bundle);
        TypedValue typedValue = new TypedValue();
        h().getTheme().resolveAttribute(R.attr.nq, typedValue, true);
        int i = typedValue.resourceId;
        if (i == 0) {
            i = R.style.g_;
        }
        h().getTheme().applyStyle(i, false);
        j jVar = new j(k());
        this.W = jVar;
        jVar.j = this;
        Bundle bundle2 = this.g;
        G0(bundle, bundle2 != null ? bundle2.getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT") : null);
    }

    @Override // androidx.fragment.app.Fragment
    public View P(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TypedArray obtainStyledAttributes = k().obtainStyledAttributes(null, n.h, R.attr.nk, 0);
        this.a0 = obtainStyledAttributes.getResourceId(0, this.a0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(2, -1);
        boolean z = obtainStyledAttributes.getBoolean(3, true);
        obtainStyledAttributes.recycle();
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(k());
        View inflate = cloneInContext.inflate(this.a0, viewGroup, false);
        View findViewById = inflate.findViewById(android.R.id.list_container);
        if (!(findViewById instanceof ViewGroup)) {
            throw new IllegalStateException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) findViewById;
        RecyclerView H0 = H0(cloneInContext, viewGroup2);
        if (H0 == null) {
            throw new RuntimeException("Could not create RecyclerView");
        }
        this.X = H0;
        H0.addItemDecoration(this.V);
        c cVar = this.V;
        Objects.requireNonNull(cVar);
        cVar.f1043b = drawable != null ? drawable.getIntrinsicHeight() : 0;
        cVar.f1042a = drawable;
        f.this.X.invalidateItemDecorations();
        if (dimensionPixelSize != -1) {
            c cVar2 = this.V;
            cVar2.f1043b = dimensionPixelSize;
            f.this.X.invalidateItemDecorations();
        }
        this.V.f1044c = z;
        if (this.X.getParent() == null) {
            viewGroup2.addView(this.X);
        }
        this.b0.post(this.c0);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void R() {
        this.b0.removeCallbacks(this.c0);
        this.b0.removeMessages(1);
        if (this.Y) {
            this.X.setAdapter(null);
            PreferenceScreen preferenceScreen = this.W.g;
            if (preferenceScreen != null) {
                preferenceScreen.s();
            }
        }
        this.X = null;
        this.E = true;
    }

    @Override // androidx.preference.DialogPreference.a
    public <T extends Preference> T b(CharSequence charSequence) {
        PreferenceScreen preferenceScreen;
        j jVar = this.W;
        if (jVar == null || (preferenceScreen = jVar.g) == null) {
            return null;
        }
        return (T) preferenceScreen.H(charSequence);
    }

    @Override // androidx.fragment.app.Fragment
    public void g0(Bundle bundle) {
        PreferenceScreen preferenceScreen = this.W.g;
        if (preferenceScreen != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreen.b(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void h0() {
        this.E = true;
        j jVar = this.W;
        jVar.h = this;
        jVar.i = this;
    }

    @Override // androidx.fragment.app.Fragment
    public void i0() {
        this.E = true;
        j jVar = this.W;
        jVar.h = null;
        jVar.i = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void j0(View view, Bundle bundle) {
        PreferenceScreen preferenceScreen;
        Bundle bundle2;
        PreferenceScreen preferenceScreen2;
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreen2 = this.W.g) != null) {
            preferenceScreen2.a(bundle2);
        }
        if (this.Y && (preferenceScreen = this.W.g) != null) {
            this.X.setAdapter(new g(preferenceScreen));
            preferenceScreen.n();
        }
        this.Z = true;
    }
}
