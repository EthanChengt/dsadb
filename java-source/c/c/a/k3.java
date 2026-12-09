package c.c.a;

import androidx.core.widget.NestedScrollView;
import com.didjdk.adbhelper.FastbootActivity;

/* loaded from: classes.dex */
public class k3 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NestedScrollView f1871b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f1872c;

    public k3(FastbootActivity fastbootActivity, NestedScrollView nestedScrollView) {
        this.f1872c = fastbootActivity;
        this.f1871b = nestedScrollView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1871b.q(130);
        this.f1872c.P.requestFocus();
    }
}
