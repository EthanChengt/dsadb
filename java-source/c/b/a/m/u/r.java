package c.b.a.m.u;

import android.util.Log;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class r extends Exception {
    public static final StackTraceElement[] g = new StackTraceElement[0];

    /* renamed from: b, reason: collision with root package name */
    public final List<Throwable> f1470b;

    /* renamed from: c, reason: collision with root package name */
    public c.b.a.m.m f1471c;
    public c.b.a.m.a d;
    public Class<?> e;
    public String f;

    public static final class a implements Appendable {

        /* renamed from: b, reason: collision with root package name */
        public final Appendable f1472b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f1473c = true;

        public a(Appendable appendable) {
            this.f1472b = appendable;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c2) {
            if (this.f1473c) {
                this.f1473c = false;
                this.f1472b.append("  ");
            }
            this.f1473c = c2 == '\n';
            this.f1472b.append(c2);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            if (charSequence == null) {
                charSequence = "";
            }
            append(charSequence, 0, charSequence.length());
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i, int i2) {
            if (charSequence == null) {
                charSequence = "";
            }
            boolean z = false;
            if (this.f1473c) {
                this.f1473c = false;
                this.f1472b.append("  ");
            }
            if (charSequence.length() > 0 && charSequence.charAt(i2 - 1) == '\n') {
                z = true;
            }
            this.f1473c = z;
            this.f1472b.append(charSequence, i, i2);
            return this;
        }
    }

    public r(String str) {
        List<Throwable> emptyList = Collections.emptyList();
        this.f = str;
        setStackTrace(g);
        this.f1470b = emptyList;
    }

    public r(String str, List<Throwable> list) {
        this.f = str;
        setStackTrace(g);
        this.f1470b = list;
    }

    public static void b(List<Throwable> list, Appendable appendable) {
        try {
            c(list, appendable);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void c(List<Throwable> list, Appendable appendable) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            appendable.append("Cause (").append(String.valueOf(i2)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i);
            if (th instanceof r) {
                ((r) th).f(appendable);
            } else {
                d(th, appendable);
            }
            i = i2;
        }
    }

    public static void d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    public final void a(Throwable th, List<Throwable> list) {
        if (!(th instanceof r)) {
            list.add(th);
            return;
        }
        Iterator<Throwable> it = ((r) th).f1470b.iterator();
        while (it.hasNext()) {
            a(it.next(), list);
        }
    }

    public void e(String str) {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            StringBuilder e = c.a.a.a.a.e("Root cause (");
            int i2 = i + 1;
            e.append(i2);
            e.append(" of ");
            e.append(size);
            e.append(")");
            Log.i(str, e.toString(), (Throwable) arrayList.get(i));
            i = i2;
        }
    }

    public final void f(Appendable appendable) {
        d(this, appendable);
        b(this.f1470b, new a(appendable));
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f);
        String str4 = "";
        if (this.e != null) {
            StringBuilder e = c.a.a.a.a.e(", ");
            e.append(this.e);
            str = e.toString();
        } else {
            str = "";
        }
        sb.append(str);
        if (this.d != null) {
            StringBuilder e2 = c.a.a.a.a.e(", ");
            e2.append(this.d);
            str2 = e2.toString();
        } else {
            str2 = "";
        }
        sb.append(str2);
        if (this.f1471c != null) {
            StringBuilder e3 = c.a.a.a.a.e(", ");
            e3.append(this.f1471c);
            str4 = e3.toString();
        }
        sb.append(str4);
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            str3 = "\nThere was 1 root cause:";
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            str3 = " root causes:";
        }
        sb.append(str3);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Throwable th = (Throwable) it.next();
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        f(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        f(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        f(printWriter);
    }

    public r(String str, Throwable th) {
        List<Throwable> singletonList = Collections.singletonList(th);
        this.f = str;
        setStackTrace(g);
        this.f1470b = singletonList;
    }
}
