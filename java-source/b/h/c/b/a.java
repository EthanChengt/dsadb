package b.h.c.b;

import android.content.res.ColorStateList;
import android.graphics.Shader;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Shader f735a;

    /* renamed from: b, reason: collision with root package name */
    public final ColorStateList f736b;

    /* renamed from: c, reason: collision with root package name */
    public int f737c;

    public a(Shader shader, ColorStateList colorStateList, int i) {
        this.f735a = shader;
        this.f736b = colorStateList;
        this.f737c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01c1, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r2.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static b.h.c.b.a a(android.content.res.Resources r29, int r30, android.content.res.Resources.Theme r31) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.h.c.b.a.a(android.content.res.Resources, int, android.content.res.Resources$Theme):b.h.c.b.a");
    }

    public boolean b() {
        return this.f735a != null;
    }

    public boolean c() {
        ColorStateList colorStateList;
        return this.f735a == null && (colorStateList = this.f736b) != null && colorStateList.isStateful();
    }

    public boolean d(int[] iArr) {
        if (c()) {
            ColorStateList colorStateList = this.f736b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f737c) {
                this.f737c = colorForState;
                return true;
            }
        }
        return false;
    }
}
