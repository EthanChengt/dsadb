package b.t.b;

import android.view.View;

/* loaded from: classes.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    public final b f1128a;

    /* renamed from: b, reason: collision with root package name */
    public a f1129b = new a();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f1130a = 0;

        /* renamed from: b, reason: collision with root package name */
        public int f1131b;

        /* renamed from: c, reason: collision with root package name */
        public int f1132c;
        public int d;
        public int e;

        public boolean a() {
            int i = this.f1130a;
            if ((i & 7) != 0 && (i & (b(this.d, this.f1131b) << 0)) == 0) {
                return false;
            }
            int i2 = this.f1130a;
            if ((i2 & 112) != 0 && (i2 & (b(this.d, this.f1132c) << 4)) == 0) {
                return false;
            }
            int i3 = this.f1130a;
            if ((i3 & 1792) != 0 && (i3 & (b(this.e, this.f1131b) << 8)) == 0) {
                return false;
            }
            int i4 = this.f1130a;
            return (i4 & 28672) == 0 || (i4 & (b(this.e, this.f1132c) << 12)) != 0;
        }

        public int b(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }
    }

    public interface b {
        View a(int i);

        int b();

        int c();

        int d(View view);

        int e(View view);
    }

    public y(b bVar) {
        this.f1128a = bVar;
    }

    public View a(int i, int i2, int i3, int i4) {
        int c2 = this.f1128a.c();
        int b2 = this.f1128a.b();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View a2 = this.f1128a.a(i);
            int e = this.f1128a.e(a2);
            int d = this.f1128a.d(a2);
            a aVar = this.f1129b;
            aVar.f1131b = c2;
            aVar.f1132c = b2;
            aVar.d = e;
            aVar.e = d;
            if (i3 != 0) {
                aVar.f1130a = 0;
                aVar.f1130a = i3 | 0;
                if (aVar.a()) {
                    return a2;
                }
            }
            if (i4 != 0) {
                a aVar2 = this.f1129b;
                aVar2.f1130a = 0;
                aVar2.f1130a = i4 | 0;
                if (aVar2.a()) {
                    view = a2;
                }
            }
            i += i5;
        }
        return view;
    }

    public boolean b(View view, int i) {
        a aVar = this.f1129b;
        int c2 = this.f1128a.c();
        int b2 = this.f1128a.b();
        int e = this.f1128a.e(view);
        int d = this.f1128a.d(view);
        aVar.f1131b = c2;
        aVar.f1132c = b2;
        aVar.d = e;
        aVar.e = d;
        if (i == 0) {
            return false;
        }
        a aVar2 = this.f1129b;
        aVar2.f1130a = 0;
        aVar2.f1130a = 0 | i;
        return aVar2.a();
    }
}
