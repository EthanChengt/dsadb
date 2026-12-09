package c.c.a;

import android.os.Handler;
import com.didjdk.adbhelper.FastbootActivity;

/* loaded from: classes.dex */
public class j3 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f1863b;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.a.a.a.a.g(c.a.a.a.a.e("fastboot getvar serialno 2>&1;echo "), j3.this.f1863b.r, j3.this.f1863b.R);
        }
    }

    public j3(FastbootActivity fastbootActivity) {
        this.f1863b = fastbootActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        new Handler().postDelayed(new a(), 1000L);
    }
}
