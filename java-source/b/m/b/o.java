package b.m.b;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public abstract class o<E> extends k {

    /* renamed from: b, reason: collision with root package name */
    public final Activity f964b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f965c;
    public final Handler d;
    public final r e;

    public o(e eVar) {
        Handler handler = new Handler();
        this.e = new t();
        this.f964b = eVar;
        b.h.b.f.f(eVar, "context == null");
        this.f965c = eVar;
        b.h.b.f.f(handler, "handler == null");
        this.d = handler;
    }

    public abstract void f(Fragment fragment);

    public abstract E h();

    public abstract LayoutInflater i();

    public abstract boolean j(Fragment fragment);

    public abstract void k(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle);

    public abstract void l();
}
