package c.b.a.m.v;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Objects;

/* loaded from: classes.dex */
public class g implements c.b.a.m.m {

    /* renamed from: b, reason: collision with root package name */
    public final h f1503b;

    /* renamed from: c, reason: collision with root package name */
    public final URL f1504c;
    public final String d;
    public String e;
    public URL f;
    public volatile byte[] g;
    public int h;

    public g(String str) {
        h hVar = h.f1505a;
        this.f1504c = null;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.d = str;
        Objects.requireNonNull(hVar, "Argument must not be null");
        this.f1503b = hVar;
    }

    @Override // c.b.a.m.m
    public void a(MessageDigest messageDigest) {
        if (this.g == null) {
            this.g = c().getBytes(c.b.a.m.m.f1314a);
        }
        messageDigest.update(this.g);
    }

    public String c() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        URL url = this.f1504c;
        Objects.requireNonNull(url, "Argument must not be null");
        return url.toString();
    }

    public URL d() {
        if (this.f == null) {
            if (TextUtils.isEmpty(this.e)) {
                String str = this.d;
                if (TextUtils.isEmpty(str)) {
                    URL url = this.f1504c;
                    Objects.requireNonNull(url, "Argument must not be null");
                    str = url.toString();
                }
                this.e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f = new URL(this.e);
        }
        return this.f;
    }

    @Override // c.b.a.m.m
    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return c().equals(gVar.c()) && this.f1503b.equals(gVar.f1503b);
    }

    @Override // c.b.a.m.m
    public int hashCode() {
        if (this.h == 0) {
            int hashCode = c().hashCode();
            this.h = hashCode;
            this.h = this.f1503b.hashCode() + (hashCode * 31);
        }
        return this.h;
    }

    public String toString() {
        return c();
    }

    public g(URL url) {
        h hVar = h.f1505a;
        Objects.requireNonNull(url, "Argument must not be null");
        this.f1504c = url;
        this.d = null;
        Objects.requireNonNull(hVar, "Argument must not be null");
        this.f1503b = hVar;
    }
}
