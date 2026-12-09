package c.b.a.m.v;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class j implements h {

    /* renamed from: b, reason: collision with root package name */
    public final Map<String, List<i>> f1506b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Map<String, String> f1507c;

    public static final class a {

        /* renamed from: b, reason: collision with root package name */
        public static final String f1508b;

        /* renamed from: c, reason: collision with root package name */
        public static final Map<String, List<i>> f1509c;

        /* renamed from: a, reason: collision with root package name */
        public Map<String, List<i>> f1510a = f1509c;

        static {
            String property = System.getProperty("http.agent");
            if (!TextUtils.isEmpty(property)) {
                int length = property.length();
                StringBuilder sb = new StringBuilder(property.length());
                for (int i = 0; i < length; i++) {
                    char charAt = property.charAt(i);
                    if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                        charAt = '?';
                    }
                    sb.append(charAt);
                }
                property = sb.toString();
            }
            f1508b = property;
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(property)) {
                hashMap.put("User-Agent", Collections.singletonList(new b(property)));
            }
            f1509c = Collections.unmodifiableMap(hashMap);
        }
    }

    public static final class b implements i {

        /* renamed from: a, reason: collision with root package name */
        public final String f1511a;

        public b(String str) {
            this.f1511a = str;
        }

        @Override // c.b.a.m.v.i
        public String a() {
            return this.f1511a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f1511a.equals(((b) obj).f1511a);
            }
            return false;
        }

        public int hashCode() {
            return this.f1511a.hashCode();
        }

        public String toString() {
            StringBuilder e = c.a.a.a.a.e("StringHeaderFactory{value='");
            e.append(this.f1511a);
            e.append('\'');
            e.append('}');
            return e.toString();
        }
    }

    public j(Map<String, List<i>> map) {
        this.f1506b = Collections.unmodifiableMap(map);
    }

    @Override // c.b.a.m.v.h
    public Map<String, String> a() {
        if (this.f1507c == null) {
            synchronized (this) {
                if (this.f1507c == null) {
                    this.f1507c = Collections.unmodifiableMap(b());
                }
            }
        }
        return this.f1507c;
    }

    public final Map<String, String> b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<i>> entry : this.f1506b.entrySet()) {
            List<i> value = entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = value.size();
            for (int i = 0; i < size; i++) {
                String a2 = value.get(i).a();
                if (!TextUtils.isEmpty(a2)) {
                    sb.append(a2);
                    if (i != value.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                hashMap.put(entry.getKey(), sb2);
            }
        }
        return hashMap;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f1506b.equals(((j) obj).f1506b);
        }
        return false;
    }

    public int hashCode() {
        return this.f1506b.hashCode();
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("LazyHeaders{headers=");
        e.append(this.f1506b);
        e.append('}');
        return e.toString();
    }
}
