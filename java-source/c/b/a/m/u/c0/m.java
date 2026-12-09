package c.b.a.m.u.c0;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class m implements k {
    public static final Bitmap.Config[] d;
    public static final Bitmap.Config[] e;
    public static final Bitmap.Config[] f;
    public static final Bitmap.Config[] g;
    public static final Bitmap.Config[] h;

    /* renamed from: a, reason: collision with root package name */
    public final c f1372a = new c();

    /* renamed from: b, reason: collision with root package name */
    public final g<b, Bitmap> f1373b = new g<>();

    /* renamed from: c, reason: collision with root package name */
    public final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f1374c = new HashMap();

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1375a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f1375a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1375a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1375a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1375a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b implements l {

        /* renamed from: a, reason: collision with root package name */
        public final c f1376a;

        /* renamed from: b, reason: collision with root package name */
        public int f1377b;

        /* renamed from: c, reason: collision with root package name */
        public Bitmap.Config f1378c;

        public b(c cVar) {
            this.f1376a = cVar;
        }

        @Override // c.b.a.m.u.c0.l
        public void a() {
            this.f1376a.c(this);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f1377b == bVar.f1377b && c.b.a.s.j.b(this.f1378c, bVar.f1378c);
        }

        public int hashCode() {
            int i = this.f1377b * 31;
            Bitmap.Config config = this.f1378c;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return m.c(this.f1377b, this.f1378c);
        }
    }

    public static class c extends c.b.a.m.u.c0.c<b> {
        @Override // c.b.a.m.u.c0.c
        public b a() {
            return new b(this);
        }

        public b d(int i, Bitmap.Config config) {
            b b2 = b();
            b2.f1377b = i;
            b2.f1378c = config;
            return b2;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        d = configArr;
        e = configArr;
        f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> d2 = d(bitmap.getConfig());
        Integer num2 = (Integer) d2.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                d2.remove(num);
                return;
            } else {
                d2.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + e(bitmap) + ", this: " + this);
    }

    public Bitmap b(int i, int i2, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int c2 = c.b.a.s.j.c(i, i2, config);
        b b2 = this.f1372a.b();
        b2.f1377b = c2;
        b2.f1378c = config;
        int i3 = 0;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i4 = a.f1375a[config.ordinal()];
            configArr = i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 4 ? new Bitmap.Config[]{config} : h : g : f : d;
        } else {
            configArr = e;
        }
        int length = configArr.length;
        while (true) {
            if (i3 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i3];
            Integer ceilingKey = d(config2).ceilingKey(Integer.valueOf(c2));
            if (ceilingKey == null || ceilingKey.intValue() > c2 * 8) {
                i3++;
            } else if (ceilingKey.intValue() != c2 || (config2 != null ? !config2.equals(config) : config != null)) {
                this.f1372a.c(b2);
                b2 = this.f1372a.d(ceilingKey.intValue(), config2);
            }
        }
        Bitmap a2 = this.f1373b.a(b2);
        if (a2 != null) {
            a(Integer.valueOf(b2.f1377b), a2);
            a2.reconfigure(i, i2, config);
        }
        return a2;
    }

    public final NavigableMap<Integer, Integer> d(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f1374c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f1374c.put(config, treeMap);
        return treeMap;
    }

    public String e(Bitmap bitmap) {
        return c(c.b.a.s.j.d(bitmap), bitmap.getConfig());
    }

    public void f(Bitmap bitmap) {
        b d2 = this.f1372a.d(c.b.a.s.j.d(bitmap), bitmap.getConfig());
        this.f1373b.b(d2, bitmap);
        NavigableMap<Integer, Integer> d3 = d(bitmap.getConfig());
        Integer num = (Integer) d3.get(Integer.valueOf(d2.f1377b));
        d3.put(Integer.valueOf(d2.f1377b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public String toString() {
        StringBuilder e2 = c.a.a.a.a.e("SizeConfigStrategy{groupedMap=");
        e2.append(this.f1373b);
        e2.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f1374c.entrySet()) {
            e2.append(entry.getKey());
            e2.append('[');
            e2.append(entry.getValue());
            e2.append("], ");
        }
        if (!this.f1374c.isEmpty()) {
            e2.replace(e2.length() - 2, e2.length(), "");
        }
        e2.append(")}");
        return e2.toString();
    }
}
