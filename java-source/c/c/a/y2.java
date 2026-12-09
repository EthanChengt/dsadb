package c.c.a;

import android.os.Bundle;

/* loaded from: classes.dex */
public class y2 extends b.b.c.j {
    @Override // b.b.c.j, b.m.b.e, androidx.activity.ComponentActivity, b.h.b.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v2.f1945a.add(this);
    }

    @Override // b.b.c.j, b.m.b.e, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        v2.f1945a.remove(this);
    }
}
