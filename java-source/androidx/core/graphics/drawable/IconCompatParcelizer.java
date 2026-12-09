package androidx.core.graphics.drawable;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0067, code lost:
    
        if (r8 != 5) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.core.graphics.drawable.IconCompat read(b.y.a r8) {
        /*
            androidx.core.graphics.drawable.IconCompat r0 = new androidx.core.graphics.drawable.IconCompat
            r0.<init>()
            int r1 = r0.f125a
            r2 = 1
            int r1 = r8.k(r1, r2)
            r0.f125a = r1
            byte[] r1 = r0.f127c
            r3 = 2
            boolean r4 = r8.i(r3)
            if (r4 != 0) goto L18
            goto L1c
        L18:
            byte[] r1 = r8.g()
        L1c:
            r0.f127c = r1
            android.os.Parcelable r1 = r0.d
            r4 = 3
            android.os.Parcelable r1 = r8.m(r1, r4)
            r0.d = r1
            int r1 = r0.e
            r5 = 4
            int r1 = r8.k(r1, r5)
            r0.e = r1
            int r1 = r0.f
            r6 = 5
            int r1 = r8.k(r1, r6)
            r0.f = r1
            android.content.res.ColorStateList r1 = r0.g
            r7 = 6
            android.os.Parcelable r1 = r8.m(r1, r7)
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1
            r0.g = r1
            java.lang.String r1 = r0.i
            r7 = 7
            boolean r7 = r8.i(r7)
            if (r7 != 0) goto L4e
            goto L52
        L4e:
            java.lang.String r1 = r8.n()
        L52:
            r0.i = r1
            android.graphics.PorterDuff$Mode r8 = android.graphics.PorterDuff.Mode.valueOf(r1)
            r0.h = r8
            int r8 = r0.f125a
            r1 = -1
            if (r8 == r1) goto L8f
            if (r8 == r2) goto L7d
            if (r8 == r3) goto L6f
            if (r8 == r4) goto L6a
            if (r8 == r5) goto L6f
            if (r8 == r6) goto L7d
            goto L95
        L6a:
            byte[] r8 = r0.f127c
            r0.f126b = r8
            goto L95
        L6f:
            java.lang.String r8 = new java.lang.String
            byte[] r1 = r0.f127c
            java.lang.String r2 = "UTF-16"
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r2)
            r8.<init>(r1, r2)
            goto L93
        L7d:
            android.os.Parcelable r8 = r0.d
            if (r8 == 0) goto L82
            goto L93
        L82:
            byte[] r8 = r0.f127c
            r0.f126b = r8
            r0.f125a = r4
            r1 = 0
            r0.e = r1
            int r8 = r8.length
            r0.f = r8
            goto L95
        L8f:
            android.os.Parcelable r8 = r0.d
            if (r8 == 0) goto L96
        L93:
            r0.f126b = r8
        L95:
            return r0
        L96:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Invalid icon"
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompatParcelizer.read(b.y.a):androidx.core.graphics.drawable.IconCompat");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r0 != 5) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void write(androidx.core.graphics.drawable.IconCompat r8, b.y.a r9) {
        /*
            java.util.Objects.requireNonNull(r9)
            android.graphics.PorterDuff$Mode r0 = r8.h
            java.lang.String r0 = r0.name()
            r8.i = r0
            int r0 = r8.f125a
            r1 = 5
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = -1
            if (r0 == r6) goto L49
            if (r0 == r5) goto L49
            java.lang.String r7 = "UTF-16"
            if (r0 == r4) goto L3a
            if (r0 == r3) goto L33
            if (r0 == r2) goto L22
            if (r0 == r1) goto L49
            goto L4f
        L22:
            java.lang.Object r0 = r8.f126b
            java.lang.String r0 = r0.toString()
            java.nio.charset.Charset r7 = java.nio.charset.Charset.forName(r7)
            byte[] r0 = r0.getBytes(r7)
            r8.f127c = r0
            goto L4f
        L33:
            java.lang.Object r0 = r8.f126b
            byte[] r0 = (byte[]) r0
            r8.f127c = r0
            goto L4f
        L3a:
            java.lang.Object r0 = r8.f126b
            java.lang.String r0 = (java.lang.String) r0
            java.nio.charset.Charset r7 = java.nio.charset.Charset.forName(r7)
            byte[] r0 = r0.getBytes(r7)
            r8.f127c = r0
            goto L4f
        L49:
            java.lang.Object r0 = r8.f126b
            android.os.Parcelable r0 = (android.os.Parcelable) r0
            r8.d = r0
        L4f:
            int r0 = r8.f125a
            if (r6 == r0) goto L59
            r9.p(r5)
            r9.t(r0)
        L59:
            byte[] r0 = r8.f127c
            if (r0 == 0) goto L63
            r9.p(r4)
            r9.r(r0)
        L63:
            android.os.Parcelable r0 = r8.d
            if (r0 == 0) goto L6d
            r9.p(r3)
            r9.u(r0)
        L6d:
            int r0 = r8.e
            if (r0 == 0) goto L77
            r9.p(r2)
            r9.t(r0)
        L77:
            int r0 = r8.f
            if (r0 == 0) goto L81
            r9.p(r1)
            r9.t(r0)
        L81:
            android.content.res.ColorStateList r0 = r8.g
            if (r0 == 0) goto L8c
            r1 = 6
            r9.p(r1)
            r9.u(r0)
        L8c:
            java.lang.String r8 = r8.i
            if (r8 == 0) goto L97
            r0 = 7
            r9.p(r0)
            r9.v(r8)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompatParcelizer.write(androidx.core.graphics.drawable.IconCompat, b.y.a):void");
    }
}
