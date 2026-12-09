package b.h.g;

import android.util.Base64;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f768a;

    /* renamed from: b, reason: collision with root package name */
    public final String f769b;

    /* renamed from: c, reason: collision with root package name */
    public final String f770c;
    public final List<List<byte[]>> d;
    public final String e;

    public a(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f768a = str;
        this.f769b = str2;
        this.f770c = str3;
        Objects.requireNonNull(list);
        this.d = list;
        this.e = str + "-" + str2 + "-" + str3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder e = c.a.a.a.a.e("FontRequest {mProviderAuthority: ");
        e.append(this.f768a);
        e.append(", mProviderPackage: ");
        e.append(this.f769b);
        e.append(", mQuery: ");
        e.append(this.f770c);
        e.append(", mCertificates:");
        sb.append(e.toString());
        for (int i = 0; i < this.d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        return c.a.a.a.a.q(sb, "}", "mCertificatesArray: 0");
    }
}
