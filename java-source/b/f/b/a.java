package b.f.b;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class a extends b {
    public int g;
    public int h;
    public b.f.a.h.a i;

    public a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // b.f.b.b
    public void b(AttributeSet attributeSet) {
        super.b(null);
        b.f.a.h.a aVar = new b.f.a.h.a();
        this.i = aVar;
        this.e = aVar;
        f();
    }

    public int getType() {
        return this.g;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.i.m0 = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        if (r5 == 6) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (r5 == 6) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setType(int r5) {
        /*
            r4 = this;
            r4.g = r5
            r4.h = r5
            android.content.res.Resources r5 = r4.getResources()
            android.content.res.Configuration r5 = r5.getConfiguration()
            int r5 = r5.getLayoutDirection()
            r0 = 0
            r1 = 1
            if (r1 != r5) goto L16
            r5 = 1
            goto L17
        L16:
            r5 = 0
        L17:
            r2 = 6
            r3 = 5
            if (r5 == 0) goto L25
            int r5 = r4.g
            if (r5 != r3) goto L22
        L1f:
            r4.h = r1
            goto L2f
        L22:
            if (r5 != r2) goto L2f
            goto L29
        L25:
            int r5 = r4.g
            if (r5 != r3) goto L2c
        L29:
            r4.h = r0
            goto L2f
        L2c:
            if (r5 != r2) goto L2f
            goto L1f
        L2f:
            b.f.a.h.a r5 = r4.i
            int r0 = r4.h
            r5.k0 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b.f.b.a.setType(int):void");
    }
}
