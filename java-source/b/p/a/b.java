package b.p.a;

import b.e.i;
import b.h.b.f;
import b.o.g;
import b.o.l;
import b.o.m;
import b.o.p;
import b.o.q;
import b.o.r;
import b.o.s;
import b.o.t;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Objects;

/* loaded from: classes.dex */
public class b extends b.p.a.a {

    /* renamed from: a, reason: collision with root package name */
    public final g f1020a;

    /* renamed from: b, reason: collision with root package name */
    public final C0036b f1021b;

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<D>] */
    public static class a<D> extends l<D> {
        @Override // androidx.lifecycle.LiveData
        public void d() {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        public void e() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void f(m<? super D> mVar) {
            super.f(mVar);
        }

        @Override // b.o.l
        public void g(D d) {
            super.g(d);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(0);
            sb.append(" : ");
            f.c(null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* renamed from: b.p.a.b$b, reason: collision with other inner class name */
    public static class C0036b extends p {

        /* renamed from: c, reason: collision with root package name */
        public static final q f1022c = new a();

        /* renamed from: b, reason: collision with root package name */
        public i<a> f1023b = new i<>(10);

        /* renamed from: b.p.a.b$b$a */
        public static class a implements q {
            public <T extends p> T a(Class<T> cls) {
                return new C0036b();
            }
        }

        @Override // b.o.p
        public void a() {
            if (this.f1023b.i() > 0) {
                Objects.requireNonNull(this.f1023b.j(0));
                throw null;
            }
            i<a> iVar = this.f1023b;
            int i = iVar.e;
            Object[] objArr = iVar.d;
            for (int i2 = 0; i2 < i; i2++) {
                objArr[i2] = null;
            }
            iVar.e = 0;
            iVar.f642b = false;
        }
    }

    public b(g gVar, t tVar) {
        this.f1020a = gVar;
        Object obj = C0036b.f1022c;
        String canonicalName = C0036b.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        String o = c.a.a.a.a.o("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
        p pVar = tVar.f1019a.get(o);
        if (!C0036b.class.isInstance(pVar)) {
            pVar = obj instanceof r ? ((r) obj).a(o, C0036b.class) : ((C0036b.a) obj).a(C0036b.class);
            p put = tVar.f1019a.put(o, pVar);
            if (put != null) {
                put.a();
            }
        } else if (obj instanceof s) {
        }
        this.f1021b = (C0036b) pVar;
    }

    @Override // b.p.a.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C0036b c0036b = this.f1021b;
        if (c0036b.f1023b.i() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            if (c0036b.f1023b.i() <= 0) {
                return;
            }
            a j = c0036b.f1023b.j(0);
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(c0036b.f1023b.f(0));
            printWriter.print(": ");
            printWriter.println(j.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            throw null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        f.c(this.f1020a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
