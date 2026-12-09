package b.f.a.h;

import b.f.a.g;

/* loaded from: classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    public final d f667b;

    /* renamed from: c, reason: collision with root package name */
    public final b f668c;
    public c d;
    public b.f.a.g i;

    /* renamed from: a, reason: collision with root package name */
    public j f666a = new j(this);
    public int e = 0;
    public int f = -1;
    public a g = a.NONE;
    public int h = 0;

    public enum a {
        NONE,
        STRONG,
        WEAK
    }

    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public c(d dVar, b bVar) {
        this.f667b = dVar;
        this.f668c = bVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        if ((r6.f667b.Q > 0) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0052, code lost:
    
        if (r4 != r12) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006c, code lost:
    
        if (r4 != r12) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0085, code lost:
    
        if (r4 != r2) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(b.f.a.h.c r7, int r8, int r9, b.f.a.h.c.a r10, int r11, boolean r12) {
        /*
            r6 = this;
            r0 = 0
            r1 = 1
            if (r7 != 0) goto L14
            r7 = 0
            r6.d = r7
            r6.e = r0
            r7 = -1
            r6.f = r7
            b.f.a.h.c$a r7 = b.f.a.h.c.a.NONE
            r6.g = r7
            r7 = 2
            r6.h = r7
            return r1
        L14:
            if (r12 != 0) goto L8b
            b.f.a.h.c$b r12 = b.f.a.h.c.b.CENTER_Y
            b.f.a.h.c$b r2 = b.f.a.h.c.b.CENTER_X
            b.f.a.h.c$b r3 = b.f.a.h.c.b.BASELINE
            b.f.a.h.c$b r4 = r7.f668c
            b.f.a.h.c$b r5 = r6.f668c
            if (r4 != r5) goto L3b
            if (r5 != r3) goto L54
            b.f.a.h.d r12 = r7.f667b
            int r12 = r12.Q
            if (r12 <= 0) goto L2c
            r12 = 1
            goto L2d
        L2c:
            r12 = 0
        L2d:
            if (r12 == 0) goto L56
            b.f.a.h.d r12 = r6.f667b
            int r12 = r12.Q
            if (r12 <= 0) goto L37
            r12 = 1
            goto L38
        L37:
            r12 = 0
        L38:
            if (r12 != 0) goto L54
            goto L56
        L3b:
            int r5 = r5.ordinal()
            switch(r5) {
                case 0: goto L56;
                case 1: goto L71;
                case 2: goto L58;
                case 3: goto L71;
                case 4: goto L58;
                case 5: goto L56;
                case 6: goto L4e;
                case 7: goto L56;
                case 8: goto L56;
                default: goto L42;
            }
        L42:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            b.f.a.h.c$b r8 = r6.f668c
            java.lang.String r8 = r8.name()
            r7.<init>(r8)
            throw r7
        L4e:
            if (r4 == r3) goto L56
            if (r4 == r2) goto L56
            if (r4 == r12) goto L56
        L54:
            r12 = 1
            goto L88
        L56:
            r12 = 0
            goto L88
        L58:
            b.f.a.h.c$b r2 = b.f.a.h.c.b.TOP
            if (r4 == r2) goto L63
            b.f.a.h.c$b r2 = b.f.a.h.c.b.BOTTOM
            if (r4 != r2) goto L61
            goto L63
        L61:
            r2 = 0
            goto L64
        L63:
            r2 = 1
        L64:
            b.f.a.h.d r3 = r7.f667b
            boolean r3 = r3 instanceof b.f.a.h.g
            if (r3 == 0) goto L6f
            if (r2 != 0) goto L54
            if (r4 != r12) goto L56
            goto L54
        L6f:
            r12 = r2
            goto L88
        L71:
            b.f.a.h.c$b r12 = b.f.a.h.c.b.LEFT
            if (r4 == r12) goto L7c
            b.f.a.h.c$b r12 = b.f.a.h.c.b.RIGHT
            if (r4 != r12) goto L7a
            goto L7c
        L7a:
            r12 = 0
            goto L7d
        L7c:
            r12 = 1
        L7d:
            b.f.a.h.d r3 = r7.f667b
            boolean r3 = r3 instanceof b.f.a.h.g
            if (r3 == 0) goto L88
            if (r12 != 0) goto L54
            if (r4 != r2) goto L56
            goto L54
        L88:
            if (r12 != 0) goto L8b
            return r0
        L8b:
            r6.d = r7
            if (r8 <= 0) goto L92
            r6.e = r8
            goto L94
        L92:
            r6.e = r0
        L94:
            r6.f = r9
            r6.g = r10
            r6.h = r11
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b.f.a.h.c.a(b.f.a.h.c, int, int, b.f.a.h.c$a, int, boolean):boolean");
    }

    public int b() {
        c cVar;
        if (this.f667b.Y == 8) {
            return 0;
        }
        int i = this.f;
        return (i <= -1 || (cVar = this.d) == null || cVar.f667b.Y != 8) ? this.e : i;
    }

    public boolean c() {
        return this.d != null;
    }

    public void d() {
        this.d = null;
        this.e = 0;
        this.f = -1;
        this.g = a.STRONG;
        this.h = 0;
        this.f666a.i();
    }

    public void e() {
        b.f.a.g gVar = this.i;
        if (gVar == null) {
            this.i = new b.f.a.g(g.a.UNRESTRICTED);
        } else {
            gVar.c();
        }
    }

    public String toString() {
        return this.f667b.Z + ":" + this.f668c.toString();
    }
}
