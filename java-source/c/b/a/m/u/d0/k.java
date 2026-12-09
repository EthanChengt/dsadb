package c.b.a.m.u.d0;

import c.b.a.m.m;
import c.b.a.s.k.a;
import c.b.a.s.k.d;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final c.b.a.s.g<m, String> f1400a = new c.b.a.s.g<>(1000);

    /* renamed from: b, reason: collision with root package name */
    public final b.h.i.c<b> f1401b = c.b.a.s.k.a.a(10, new a(this));

    public class a implements a.b<b> {
        public a(k kVar) {
        }

        @Override // c.b.a.s.k.a.b
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static final class b implements a.d {

        /* renamed from: b, reason: collision with root package name */
        public final MessageDigest f1402b;

        /* renamed from: c, reason: collision with root package name */
        public final c.b.a.s.k.d f1403c = new d.b();

        public b(MessageDigest messageDigest) {
            this.f1402b = messageDigest;
        }

        @Override // c.b.a.s.k.a.d
        public c.b.a.s.k.d a() {
            return this.f1403c;
        }
    }

    public String a(m mVar) {
        String a2;
        synchronized (this.f1400a) {
            a2 = this.f1400a.a(mVar);
        }
        if (a2 == null) {
            b b2 = this.f1401b.b();
            Objects.requireNonNull(b2, "Argument must not be null");
            b bVar = b2;
            try {
                mVar.a(bVar.f1402b);
                byte[] digest = bVar.f1402b.digest();
                char[] cArr = c.b.a.s.j.f1762b;
                synchronized (cArr) {
                    for (int i = 0; i < digest.length; i++) {
                        int i2 = digest[i] & 255;
                        int i3 = i * 2;
                        char[] cArr2 = c.b.a.s.j.f1761a;
                        cArr[i3] = cArr2[i2 >>> 4];
                        cArr[i3 + 1] = cArr2[i2 & 15];
                    }
                    a2 = new String(cArr);
                }
            } finally {
                this.f1401b.a(bVar);
            }
        }
        synchronized (this.f1400a) {
            this.f1400a.d(mVar, a2);
        }
        return a2;
    }
}
