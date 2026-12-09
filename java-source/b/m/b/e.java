package b.m.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import b.h.b.a;
import b.o.d;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class e extends ComponentActivity implements a.b, a.c {
    public final m g;
    public final b.o.h h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;
    public b.e.i<String> n;

    public class a extends o<e> implements b.o.u, b.a.c {
        public a() {
            super(e.this);
        }

        @Override // b.o.g
        public b.o.d a() {
            return e.this.h;
        }

        @Override // b.m.b.k
        public View b(int i) {
            return e.this.findViewById(i);
        }

        @Override // b.a.c
        public OnBackPressedDispatcher c() {
            return e.this.f;
        }

        @Override // b.m.b.k
        public boolean e() {
            Window window = e.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // b.m.b.o
        public void f(Fragment fragment) {
            e.this.o();
        }

        @Override // b.o.u
        public b.o.t g() {
            return e.this.g();
        }

        @Override // b.m.b.o
        public e h() {
            return e.this;
        }

        @Override // b.m.b.o
        public LayoutInflater i() {
            return e.this.getLayoutInflater().cloneInContext(e.this);
        }

        @Override // b.m.b.o
        public boolean j(Fragment fragment) {
            return !e.this.isFinishing();
        }

        @Override // b.m.b.o
        public void k(Fragment fragment, Intent intent, int i, Bundle bundle) {
            e eVar = e.this;
            eVar.l = true;
            try {
                if (i == -1) {
                    int i2 = b.h.b.a.f715b;
                    eVar.startActivityForResult(intent, -1, bundle);
                } else {
                    e.l(i);
                    int k = ((eVar.k(fragment) + 1) << 16) + (i & 65535);
                    int i3 = b.h.b.a.f715b;
                    eVar.startActivityForResult(intent, k, bundle);
                }
            } finally {
                eVar.l = false;
            }
        }

        @Override // b.m.b.o
        public void l() {
            e.this.p();
        }
    }

    public e() {
        a aVar = new a();
        b.h.b.f.f(aVar, "callbacks == null");
        this.g = new m(aVar);
        this.h = new b.o.h(this);
        this.k = true;
    }

    public static void l(int i) {
        if ((i & (-65536)) != 0) {
            throw new IllegalArgumentException("Can only use lower 16 bits for requestCode");
        }
    }

    public static boolean n(r rVar, d.b bVar) {
        boolean z = false;
        for (Fragment fragment : rVar.f971c.g()) {
            if (fragment != null) {
                o<?> oVar = fragment.t;
                if ((oVar == null ? null : oVar.h()) != null) {
                    z |= n(fragment.j(), bVar);
                }
                if (fragment.Q.f1012b.compareTo(d.b.STARTED) >= 0) {
                    fragment.Q.f(bVar);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // b.h.b.a.c
    public final void b(int i) {
        if (i != -1) {
            l(i);
        }
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.i);
        printWriter.print(" mResumed=");
        printWriter.print(this.j);
        printWriter.print(" mStopped=");
        printWriter.print(this.k);
        if (getApplication() != null) {
            b.p.a.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
        }
        this.g.f961a.e.x(str, fileDescriptor, printWriter, strArr);
    }

    public final int k(Fragment fragment) {
        if (this.n.i() >= 65534) {
            throw new IllegalStateException("Too many pending Fragment activity results.");
        }
        while (true) {
            b.e.i<String> iVar = this.n;
            int i = this.m;
            if (iVar.f642b) {
                iVar.c();
            }
            if (b.e.d.a(iVar.f643c, iVar.e, i) < 0) {
                int i2 = this.m;
                this.n.g(i2, fragment.f);
                this.m = (this.m + 1) % 65534;
                return i2;
            }
            this.m = (this.m + 1) % 65534;
        }
    }

    public r m() {
        return this.g.f961a.e;
    }

    public void o() {
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.g.a();
        int i3 = i >> 16;
        if (i3 == 0) {
            int i4 = b.h.b.a.f715b;
            super.onActivityResult(i, i2, intent);
            return;
        }
        int i5 = i3 - 1;
        String d = this.n.d(i5);
        this.n.h(i5);
        if (d == null) {
            Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
            return;
        }
        Fragment I = this.g.f961a.e.I(d);
        if (I != null) {
            I.G();
            return;
        }
        Log.w("FragmentActivity", "Activity result no fragment exists for who: " + d);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.g.a();
        this.g.f961a.e.j(configuration);
    }

    @Override // androidx.activity.ComponentActivity, b.h.b.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        o<?> oVar = this.g.f961a;
        oVar.e.c(oVar, oVar, null);
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("android:support:fragments");
            o<?> oVar2 = this.g.f961a;
            if (!(oVar2 instanceof b.o.u)) {
                throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
            }
            oVar2.e.b0(parcelable);
            if (bundle.containsKey("android:support:next_request_index")) {
                this.m = bundle.getInt("android:support:next_request_index");
                int[] intArray = bundle.getIntArray("android:support:request_indicies");
                String[] stringArray = bundle.getStringArray("android:support:request_fragment_who");
                if (intArray == null || stringArray == null || intArray.length != stringArray.length) {
                    Log.w("FragmentActivity", "Invalid requestCode mapping in savedInstanceState.");
                } else {
                    this.n = new b.e.i<>(intArray.length);
                    for (int i = 0; i < intArray.length; i++) {
                        this.n.g(intArray[i], stringArray[i]);
                    }
                }
            }
        }
        if (this.n == null) {
            this.n = new b.e.i<>(10);
            this.m = 0;
        }
        super.onCreate(bundle);
        this.h.d(d.a.ON_CREATE);
        this.g.f961a.e.l();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return super.onCreatePanelMenu(i, menu);
        }
        boolean onCreatePanelMenu = super.onCreatePanelMenu(i, menu);
        m mVar = this.g;
        return onCreatePanelMenu | mVar.f961a.e.m(menu, getMenuInflater());
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View onCreateView = this.g.f961a.e.f.onCreateView(view, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(view, str, context, attributeSet) : onCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.g.f961a.e.n();
        this.h.d(d.a.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.g.f961a.e.o();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.g.f961a.e.q(menuItem);
        }
        if (i != 6) {
            return false;
        }
        return this.g.f961a.e.k(menuItem);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        this.g.f961a.e.p(z);
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        super.onNewIntent(intent);
        this.g.a();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.g.f961a.e.r(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.j = false;
        this.g.f961a.e.v(3);
        this.h.d(d.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        this.g.f961a.e.t(z);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.h.d(d.a.ON_RESUME);
        r rVar = this.g.f961a.e;
        rVar.t = false;
        rVar.u = false;
        rVar.v(4);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        return i == 0 ? super.onPreparePanel(0, view, menu) | this.g.f961a.e.u(menu) : super.onPreparePanel(i, view, menu);
    }

    @Override // android.app.Activity, b.h.b.a.b
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.g.a();
        int i2 = (i >> 16) & 65535;
        if (i2 != 0) {
            int i3 = i2 - 1;
            String d = this.n.d(i3);
            this.n.h(i3);
            if (d == null) {
                Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
                return;
            }
            Fragment I = this.g.f961a.e.I(d);
            if (I != null) {
                I.e0();
                return;
            }
            Log.w("FragmentActivity", "Activity result no fragment exists for who: " + d);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.j = true;
        this.g.a();
        this.g.f961a.e.B(true);
    }

    @Override // androidx.activity.ComponentActivity, b.h.b.g, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        while (n(m(), d.b.CREATED)) {
        }
        this.h.d(d.a.ON_STOP);
        Parcelable c0 = this.g.f961a.e.c0();
        if (c0 != null) {
            bundle.putParcelable("android:support:fragments", c0);
        }
        if (this.n.i() > 0) {
            bundle.putInt("android:support:next_request_index", this.m);
            int[] iArr = new int[this.n.i()];
            String[] strArr = new String[this.n.i()];
            for (int i = 0; i < this.n.i(); i++) {
                iArr[i] = this.n.f(i);
                strArr[i] = this.n.j(i);
            }
            bundle.putIntArray("android:support:request_indicies", iArr);
            bundle.putStringArray("android:support:request_fragment_who", strArr);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.k = false;
        if (!this.i) {
            this.i = true;
            r rVar = this.g.f961a.e;
            rVar.t = false;
            rVar.u = false;
            rVar.v(2);
        }
        this.g.a();
        this.g.f961a.e.B(true);
        this.h.d(d.a.ON_START);
        r rVar2 = this.g.f961a.e;
        rVar2.t = false;
        rVar2.u = false;
        rVar2.v(3);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.g.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.k = true;
        while (n(m(), d.b.CREATED)) {
        }
        r rVar = this.g.f961a.e;
        rVar.u = true;
        rVar.v(2);
        this.h.d(d.a.ON_STOP);
    }

    @Deprecated
    public void p() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        if (!this.l && i != -1) {
            l(i);
        }
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (!this.l && i != -1) {
            l(i);
        }
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        if (i != -1) {
            l(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        if (i != -1) {
            l(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View onCreateView = this.g.f961a.e.f.onCreateView(null, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(str, context, attributeSet) : onCreateView;
    }
}
