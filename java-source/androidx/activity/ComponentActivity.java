package androidx.activity;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import b.h.b.g;
import b.o.d;
import b.o.e;
import b.o.h;
import b.o.o;
import b.o.t;
import b.o.u;
import b.u.c;

/* loaded from: classes.dex */
public class ComponentActivity extends g implements b.o.g, u, c, b.a.c {

    /* renamed from: c, reason: collision with root package name */
    public final h f23c;
    public final b.u.b d;
    public t e;
    public final OnBackPressedDispatcher f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.super.onBackPressed();
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public t f27a;
    }

    public ComponentActivity() {
        h hVar = new h(this);
        this.f23c = hVar;
        this.d = new b.u.b(this);
        this.f = new OnBackPressedDispatcher(new a());
        int i = Build.VERSION.SDK_INT;
        hVar.a(new e() { // from class: androidx.activity.ComponentActivity.2
            @Override // b.o.e
            public void d(b.o.g gVar, d.a aVar) {
                if (aVar == d.a.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View peekDecorView = window != null ? window.peekDecorView() : null;
                    if (peekDecorView != null) {
                        peekDecorView.cancelPendingInputEvents();
                    }
                }
            }
        });
        hVar.a(new e() { // from class: androidx.activity.ComponentActivity.3
            @Override // b.o.e
            public void d(b.o.g gVar, d.a aVar) {
                if (aVar != d.a.ON_DESTROY || ComponentActivity.this.isChangingConfigurations()) {
                    return;
                }
                ComponentActivity.this.g().a();
            }
        });
        if (i <= 23) {
            hVar.a(new ImmLeaksCleaner(this));
        }
    }

    @Override // b.o.g
    public d a() {
        return this.f23c;
    }

    @Override // b.a.c
    public final OnBackPressedDispatcher c() {
        return this.f;
    }

    @Override // b.u.c
    public final b.u.a d() {
        return this.d.f1142b;
    }

    @Override // b.o.u
    public t g() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.e == null) {
            b bVar = (b) getLastNonConfigurationInstance();
            if (bVar != null) {
                this.e = bVar.f27a;
            }
            if (this.e == null) {
                this.e = new t();
            }
        }
        return this.e;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.f.a();
    }

    @Override // b.h.b.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.d.a(bundle);
        o.c(this);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        b bVar;
        t tVar = this.e;
        if (tVar == null && (bVar = (b) getLastNonConfigurationInstance()) != null) {
            tVar = bVar.f27a;
        }
        if (tVar == null) {
            return null;
        }
        b bVar2 = new b();
        bVar2.f27a = tVar;
        return bVar2;
    }

    @Override // b.h.b.g, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        h hVar = this.f23c;
        if (hVar instanceof h) {
            hVar.f(d.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.d.b(bundle);
    }
}
