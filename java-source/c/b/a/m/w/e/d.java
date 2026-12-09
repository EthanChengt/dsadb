package c.b.a.m.w.e;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import c.b.a.m.o;
import c.b.a.m.q;
import c.b.a.m.u.w;

/* loaded from: classes.dex */
public class d implements q<Uri, Drawable> {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1641a;

    public d(Context context) {
        this.f1641a = context.getApplicationContext();
    }

    @Override // c.b.a.m.q
    public /* bridge */ /* synthetic */ w<Drawable> a(Uri uri, int i, int i2, o oVar) {
        return c(uri);
    }

    @Override // c.b.a.m.q
    public boolean b(Uri uri, o oVar) {
        return uri.getScheme().equals("android.resource");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c.b.a.m.u.w c(android.net.Uri r7) {
        /*
            r6 = this;
            java.lang.String r0 = r7.getAuthority()
            android.content.Context r1 = r6.f1641a
            java.lang.String r1 = r1.getPackageName()
            boolean r1 = r0.equals(r1)
            r2 = 0
            if (r1 == 0) goto L12
            goto L26
        L12:
            android.content.Context r1 = r6.f1641a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L19
            android.content.Context r0 = r1.createPackageContext(r0, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L19
            goto L28
        L19:
            r1 = move-exception
            android.content.Context r3 = r6.f1641a
            java.lang.String r3 = r3.getPackageName()
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto La5
        L26:
            android.content.Context r0 = r6.f1641a
        L28:
            java.util.List r1 = r7.getPathSegments()
            int r3 = r1.size()
            r4 = 1
            r5 = 2
            if (r3 != r5) goto L6b
            java.util.List r1 = r7.getPathSegments()
            java.lang.String r3 = r7.getAuthority()
            java.lang.Object r2 = r1.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            android.content.res.Resources r4 = r0.getResources()
            int r3 = r4.getIdentifier(r1, r2, r3)
            if (r3 != 0) goto L5c
            android.content.res.Resources r3 = android.content.res.Resources.getSystem()
            java.lang.String r4 = "android"
            int r3 = r3.getIdentifier(r1, r2, r4)
        L5c:
            if (r3 == 0) goto L5f
            goto L81
        L5f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Failed to find resource id for: "
            java.lang.String r7 = c.a.a.a.a.m(r1, r7)
            r0.<init>(r7)
            throw r0
        L6b:
            int r1 = r1.size()
            java.lang.String r3 = "Unrecognized Uri format: "
            if (r1 != r4) goto L9b
            java.util.List r1 = r7.getPathSegments()
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.NumberFormatException -> L90
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.NumberFormatException -> L90
            int r3 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L90
        L81:
            android.content.Context r7 = r6.f1641a
            r1 = 0
            android.graphics.drawable.Drawable r7 = c.b.a.m.w.e.a.a(r7, r0, r3, r1)
            if (r7 == 0) goto L8f
            c.b.a.m.w.e.c r1 = new c.b.a.m.w.e.c
            r1.<init>(r7)
        L8f:
            return r1
        L90:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r7 = c.a.a.a.a.m(r3, r7)
            r1.<init>(r7, r0)
            throw r1
        L9b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r7 = c.a.a.a.a.m(r3, r7)
            r0.<init>(r7)
            throw r0
        La5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Failed to obtain context or unrecognized Uri format for: "
            java.lang.String r7 = c.a.a.a.a.m(r2, r7)
            r0.<init>(r7, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.a.m.w.e.d.c(android.net.Uri):c.b.a.m.u.w");
    }
}
