package c.d.a.a.f;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* loaded from: classes.dex */
public class b extends FloatingActionButton.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2274a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f2275b;

    public class a extends FloatingActionButton.a {
        public a() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
        public void b(FloatingActionButton floatingActionButton) {
            BottomAppBar.w(b.this.f2275b);
        }
    }

    public b(BottomAppBar bottomAppBar, int i) {
        this.f2275b = bottomAppBar;
        this.f2274a = i;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
    public void a(FloatingActionButton floatingActionButton) {
        BottomAppBar bottomAppBar = this.f2275b;
        int i = this.f2274a;
        int i2 = BottomAppBar.b0;
        floatingActionButton.setTranslationX(bottomAppBar.B(i));
        floatingActionButton.o(new a(), true);
    }
}
