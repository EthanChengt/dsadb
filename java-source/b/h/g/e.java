package b.h.g;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import b.e.h;
import b.h.g.f;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public static final b.e.f<String, Typeface> f777a = new b.e.f<>(16);

    /* renamed from: b, reason: collision with root package name */
    public static final f f778b = new f("fonts", 10, 10000);

    /* renamed from: c, reason: collision with root package name */
    public static final Object f779c = new Object();
    public static final h<String, ArrayList<f.c<d>>> d = new h<>();
    public static final Comparator<byte[]> e = new a();

    public static class a implements Comparator<byte[]> {
        @Override // java.util.Comparator
        public int compare(byte[] bArr, byte[] bArr2) {
            int i;
            int i2;
            byte[] bArr3 = bArr;
            byte[] bArr4 = bArr2;
            if (bArr3.length == bArr4.length) {
                for (int i3 = 0; i3 < bArr3.length; i3++) {
                    if (bArr3[i3] != bArr4[i3]) {
                        i = bArr3[i3];
                        i2 = bArr4[i3];
                    }
                }
                return 0;
            }
            i = bArr3.length;
            i2 = bArr4.length;
            return i - i2;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f780a;

        /* renamed from: b, reason: collision with root package name */
        public final c[] f781b;

        public b(int i, c[] cVarArr) {
            this.f780a = i;
            this.f781b = cVarArr;
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final Uri f782a;

        /* renamed from: b, reason: collision with root package name */
        public final int f783b;

        /* renamed from: c, reason: collision with root package name */
        public final int f784c;
        public final boolean d;
        public final int e;

        public c(Uri uri, int i, int i2, boolean z, int i3) {
            Objects.requireNonNull(uri);
            this.f782a = uri;
            this.f783b = i;
            this.f784c = i2;
            this.d = z;
            this.e = i3;
        }
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final Typeface f785a;

        /* renamed from: b, reason: collision with root package name */
        public final int f786b;

        public d(Typeface typeface, int i) {
            this.f785a = typeface;
            this.f786b = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0090 A[LOOP:1: B:14:0x004b->B:28:0x0090, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094 A[EDGE_INSN: B:29:0x0094->B:30:0x0094 BREAK  A[LOOP:1: B:14:0x004b->B:28:0x0090], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static b.h.g.e.b a(android.content.Context r20, android.os.CancellationSignal r21, b.h.g.a r22) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.h.g.e.a(android.content.Context, android.os.CancellationSignal, b.h.g.a):b.h.g.e$b");
    }

    public static d b(Context context, b.h.g.a aVar, int i) {
        try {
            b a2 = a(context, null, aVar);
            int i2 = a2.f780a;
            if (i2 != 0) {
                return new d(null, i2 == 1 ? -2 : -3);
            }
            Typeface b2 = b.h.d.c.f753a.b(context, null, a2.f781b, i);
            return new d(b2, b2 != null ? 0 : -3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new d(null, -1);
        }
    }
}
