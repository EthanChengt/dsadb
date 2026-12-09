package b.h.h;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final b.h.h.c f806a = new C0026d(null, false);

    /* renamed from: b, reason: collision with root package name */
    public static final b.h.h.c f807b = new C0026d(null, true);

    /* renamed from: c, reason: collision with root package name */
    public static final b.h.h.c f808c;
    public static final b.h.h.c d;

    public static class a implements b {

        /* renamed from: a, reason: collision with root package name */
        public static final a f809a = new a();

        @Override // b.h.h.d.b
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int i4 = 2;
            while (i < i3 && i4 == 2) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i));
                b.h.h.c cVar = d.f806a;
                if (directionality != 0) {
                    if (directionality != 1 && directionality != 2) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                break;
                            case 16:
                            case 17:
                                break;
                            default:
                                i4 = 2;
                                break;
                        }
                        i++;
                    }
                    i4 = 0;
                    i++;
                }
                i4 = 1;
                i++;
            }
            return i4;
        }
    }

    public interface b {
        int a(CharSequence charSequence, int i, int i2);
    }

    public static abstract class c implements b.h.h.c {

        /* renamed from: a, reason: collision with root package name */
        public final b f810a;

        public c(b bVar) {
            this.f810a = bVar;
        }

        public abstract boolean a();

        public boolean b(CharSequence charSequence, int i, int i2) {
            if (i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            b bVar = this.f810a;
            if (bVar == null) {
                return a();
            }
            int a2 = bVar.a(charSequence, i, i2);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                return a();
            }
            return false;
        }
    }

    /* renamed from: b.h.h.d$d, reason: collision with other inner class name */
    public static class C0026d extends c {

        /* renamed from: b, reason: collision with root package name */
        public final boolean f811b;

        public C0026d(b bVar, boolean z) {
            super(bVar);
            this.f811b = z;
        }

        @Override // b.h.h.d.c
        public boolean a() {
            return this.f811b;
        }
    }

    static {
        a aVar = a.f809a;
        f808c = new C0026d(aVar, false);
        d = new C0026d(aVar, true);
    }
}
