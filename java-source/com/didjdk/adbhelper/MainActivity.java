package com.didjdk.adbhelper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import b.m.b.r;
import b.m.b.w;
import c.c.a.a4.h;
import c.c.a.m3;
import c.c.a.r3;
import c.c.a.y2;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes.dex */
public class MainActivity extends y2 {
    public static final /* synthetic */ int M = 0;
    public ViewPager A;
    public TabLayout B;
    public TextView C;
    public TextView D;
    public FloatingActionButton E;
    public FloatingActionButton F;
    public LinearLayout G;
    public m3 H;
    public c I;
    public r3 J;
    public BroadcastReceiver K;
    public b.q.a.a L;
    public boolean q = false;
    public boolean r = false;
    public long s = 1000;
    public String t = "/data/local/tmp";
    public String u;
    public boolean v;
    public String w;
    public String x;
    public String y;
    public int z;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public native void onReceive(Context context, Intent intent);
    }

    public class b implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h f2487b;

        public b(h hVar) {
            this.f2487b = hVar;
        }

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    public class c extends w {
        public c(r rVar) {
            super(rVar);
        }

        @Override // b.z.a.a
        public native int c();
    }

    @Override // b.m.b.e, android.app.Activity
    public native void onActivityResult(int i, int i2, Intent intent);

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public native void onBackPressed();

    @Override // b.b.c.j, b.m.b.e, android.app.Activity, android.content.ComponentCallbacks
    public native void onConfigurationChanged(Configuration configuration);

    @Override // c.c.a.y2, b.b.c.j, b.m.b.e, androidx.activity.ComponentActivity, b.h.b.g, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public native boolean onCreateOptionsMenu(Menu menu);

    @Override // c.c.a.y2, b.b.c.j, b.m.b.e, android.app.Activity
    public native void onDestroy();

    @Override // b.b.c.j, android.app.Activity, android.view.KeyEvent.Callback
    public native boolean onKeyDown(int i, KeyEvent keyEvent);

    @Override // b.b.c.j, b.m.b.e, androidx.activity.ComponentActivity, b.h.b.g, android.app.Activity
    public native void onSaveInstanceState(Bundle bundle);

    @Override // b.b.c.j, b.m.b.e, android.app.Activity
    public native void onStop();

    public native void x();

    public final native void y();

    public native void z(int i);
}
