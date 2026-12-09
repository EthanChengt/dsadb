package c.b.a.m;

import android.text.TextUtils;
import java.security.MessageDigest;
import java.util.Objects;

/* loaded from: classes.dex */
public final class n<T> {
    public static final b<Object> e = new a();

    /* renamed from: a, reason: collision with root package name */
    public final T f1315a;

    /* renamed from: b, reason: collision with root package name */
    public final b<T> f1316b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1317c;
    public volatile byte[] d;

    public class a implements b<Object> {
        @Override // c.b.a.m.n.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    public interface b<T> {
        void a(byte[] bArr, T t, MessageDigest messageDigest);
    }

    public n(String str, T t, b<T> bVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f1317c = str;
        this.f1315a = t;
        Objects.requireNonNull(bVar, "Argument must not be null");
        this.f1316b = bVar;
    }

    public static <T> n<T> a(String str, T t) {
        return new n<>(str, t, e);
    }

    public boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f1317c.equals(((n) obj).f1317c);
        }
        return false;
    }

    public int hashCode() {
        return this.f1317c.hashCode();
    }

    public String toString() {
        StringBuilder e2 = c.a.a.a.a.e("Option{key='");
        e2.append(this.f1317c);
        e2.append('\'');
        e2.append('}');
        return e2.toString();
    }
}
