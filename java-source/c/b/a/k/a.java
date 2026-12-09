package c.b.a.k;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class a implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    public final File f1274b;

    /* renamed from: c, reason: collision with root package name */
    public final File f1275c;
    public final File d;
    public final File e;
    public final int f;
    public long g;
    public final int h;
    public Writer j;
    public int l;
    public long i = 0;
    public final LinkedHashMap<String, d> k = new LinkedHashMap<>(0, 0.75f, true);
    public long m = 0;
    public final ThreadPoolExecutor n = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));
    public final Callable<Void> o = new CallableC0049a();

    /* renamed from: c.b.a.k.a$a, reason: collision with other inner class name */
    public class CallableC0049a implements Callable<Void> {
        public CallableC0049a() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            synchronized (a.this) {
                a aVar = a.this;
                if (aVar.j != null) {
                    aVar.o();
                    if (a.this.h()) {
                        a.this.m();
                        a.this.l = 0;
                    }
                }
            }
            return null;
        }
    }

    public static final class b implements ThreadFactory {
        public b(CallableC0049a callableC0049a) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    public final class c {

        /* renamed from: a, reason: collision with root package name */
        public final d f1277a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean[] f1278b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f1279c;

        public c(d dVar, CallableC0049a callableC0049a) {
            this.f1277a = dVar;
            this.f1278b = dVar.e ? null : new boolean[a.this.h];
        }

        public void a() {
            a.a(a.this, this, false);
        }

        public File b(int i) {
            File file;
            synchronized (a.this) {
                d dVar = this.f1277a;
                if (dVar.f != this) {
                    throw new IllegalStateException();
                }
                if (!dVar.e) {
                    this.f1278b[i] = true;
                }
                file = dVar.d[i];
                a.this.f1274b.mkdirs();
            }
            return file;
        }
    }

    public final class d {

        /* renamed from: a, reason: collision with root package name */
        public final String f1280a;

        /* renamed from: b, reason: collision with root package name */
        public final long[] f1281b;

        /* renamed from: c, reason: collision with root package name */
        public File[] f1282c;
        public File[] d;
        public boolean e;
        public c f;
        public long g;

        public d(String str, CallableC0049a callableC0049a) {
            this.f1280a = str;
            int i = a.this.h;
            this.f1281b = new long[i];
            this.f1282c = new File[i];
            this.d = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < a.this.h; i2++) {
                sb.append(i2);
                this.f1282c[i2] = new File(a.this.f1274b, sb.toString());
                sb.append(".tmp");
                this.d[i2] = new File(a.this.f1274b, sb.toString());
                sb.setLength(length);
            }
        }

        public String a() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.f1281b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public final IOException b(String[] strArr) {
            StringBuilder e = c.a.a.a.a.e("unexpected journal line: ");
            e.append(Arrays.toString(strArr));
            throw new IOException(e.toString());
        }
    }

    public final class e {

        /* renamed from: a, reason: collision with root package name */
        public final File[] f1283a;

        public e(a aVar, String str, long j, File[] fileArr, long[] jArr, CallableC0049a callableC0049a) {
            this.f1283a = fileArr;
        }
    }

    public a(File file, int i, int i2, long j) {
        this.f1274b = file;
        this.f = i;
        this.f1275c = new File(file, "journal");
        this.d = new File(file, "journal.tmp");
        this.e = new File(file, "journal.bkp");
        this.h = i2;
        this.g = j;
    }

    public static void a(a aVar, c cVar, boolean z) {
        synchronized (aVar) {
            d dVar = cVar.f1277a;
            if (dVar.f != cVar) {
                throw new IllegalStateException();
            }
            if (z && !dVar.e) {
                for (int i = 0; i < aVar.h; i++) {
                    if (!cVar.f1278b[i]) {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                    if (!dVar.d[i].exists()) {
                        cVar.a();
                        break;
                    }
                }
            }
            for (int i2 = 0; i2 < aVar.h; i2++) {
                File file = dVar.d[i2];
                if (!z) {
                    d(file);
                } else if (file.exists()) {
                    File file2 = dVar.f1282c[i2];
                    file.renameTo(file2);
                    long j = dVar.f1281b[i2];
                    long length = file2.length();
                    dVar.f1281b[i2] = length;
                    aVar.i = (aVar.i - j) + length;
                }
            }
            aVar.l++;
            dVar.f = null;
            if (dVar.e || z) {
                dVar.e = true;
                aVar.j.append((CharSequence) "CLEAN");
                aVar.j.append(' ');
                aVar.j.append((CharSequence) dVar.f1280a);
                aVar.j.append((CharSequence) dVar.a());
                aVar.j.append('\n');
                if (z) {
                    long j2 = aVar.m;
                    aVar.m = 1 + j2;
                    dVar.g = j2;
                }
            } else {
                aVar.k.remove(dVar.f1280a);
                aVar.j.append((CharSequence) "REMOVE");
                aVar.j.append(' ');
                aVar.j.append((CharSequence) dVar.f1280a);
                aVar.j.append('\n');
            }
            f(aVar.j);
            if (aVar.i > aVar.g || aVar.h()) {
                aVar.n.submit(aVar.o);
            }
        }
    }

    @TargetApi(26)
    public static void c(Writer writer) {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void d(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    public static void f(Writer writer) {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static a i(File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                n(file2, file3, false);
            }
        }
        a aVar = new a(file, i, i2, j);
        if (aVar.f1275c.exists()) {
            try {
                aVar.k();
                aVar.j();
                return aVar;
            } catch (IOException e2) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                aVar.close();
                c.b.a.k.c.a(aVar.f1274b);
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i, i2, j);
        aVar2.m();
        return aVar2;
    }

    public static void n(File file, File file2, boolean z) {
        if (z) {
            d(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public final void b() {
        if (this.j == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.j == null) {
            return;
        }
        Iterator it = new ArrayList(this.k.values()).iterator();
        while (it.hasNext()) {
            c cVar = ((d) it.next()).f;
            if (cVar != null) {
                cVar.a();
            }
        }
        o();
        c(this.j);
        this.j = null;
    }

    public c e(String str) {
        synchronized (this) {
            b();
            d dVar = this.k.get(str);
            if (dVar == null) {
                dVar = new d(str, null);
                this.k.put(str, dVar);
            } else if (dVar.f != null) {
                return null;
            }
            c cVar = new c(dVar, null);
            dVar.f = cVar;
            this.j.append((CharSequence) "DIRTY");
            this.j.append(' ');
            this.j.append((CharSequence) str);
            this.j.append('\n');
            f(this.j);
            return cVar;
        }
    }

    public synchronized e g(String str) {
        b();
        d dVar = this.k.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.e) {
            return null;
        }
        for (File file : dVar.f1282c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.l++;
        this.j.append((CharSequence) "READ");
        this.j.append(' ');
        this.j.append((CharSequence) str);
        this.j.append('\n');
        if (h()) {
            this.n.submit(this.o);
        }
        return new e(this, str, dVar.g, dVar.f1282c, dVar.f1281b, null);
    }

    public final boolean h() {
        int i = this.l;
        return i >= 2000 && i >= this.k.size();
    }

    public final void j() {
        d(this.d);
        Iterator<d> it = this.k.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i = 0;
            if (next.f == null) {
                while (i < this.h) {
                    this.i += next.f1281b[i];
                    i++;
                }
            } else {
                next.f = null;
                while (i < this.h) {
                    d(next.f1282c[i]);
                    d(next.d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void k() {
        c.b.a.k.b bVar = new c.b.a.k.b(new FileInputStream(this.f1275c), c.b.a.k.c.f1287a);
        try {
            String b2 = bVar.b();
            String b3 = bVar.b();
            String b4 = bVar.b();
            String b5 = bVar.b();
            String b6 = bVar.b();
            if (!"libcore.io.DiskLruCache".equals(b2) || !"1".equals(b3) || !Integer.toString(this.f).equals(b4) || !Integer.toString(this.h).equals(b5) || !"".equals(b6)) {
                throw new IOException("unexpected journal header: [" + b2 + ", " + b3 + ", " + b5 + ", " + b6 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    l(bVar.b());
                    i++;
                } catch (EOFException unused) {
                    this.l = i - this.k.size();
                    if (bVar.f == -1) {
                        m();
                    } else {
                        this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f1275c, true), c.b.a.k.c.f1287a));
                    }
                    try {
                        bVar.close();
                        return;
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                bVar.close();
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final void l(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf == -1) {
            throw new IOException(c.a.a.a.a.o("unexpected journal line: ", str));
        }
        int i = indexOf + 1;
        int indexOf2 = str.indexOf(32, i);
        if (indexOf2 == -1) {
            substring = str.substring(i);
            if (indexOf == 6 && str.startsWith("REMOVE")) {
                this.k.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i, indexOf2);
        }
        d dVar = this.k.get(substring);
        if (dVar == null) {
            dVar = new d(substring, null);
            this.k.put(substring, dVar);
        }
        if (indexOf2 == -1 || indexOf != 5 || !str.startsWith("CLEAN")) {
            if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f = new c(dVar, null);
                return;
            } else {
                if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException(c.a.a.a.a.o("unexpected journal line: ", str));
                }
                return;
            }
        }
        String[] split = str.substring(indexOf2 + 1).split(" ");
        dVar.e = true;
        dVar.f = null;
        if (split.length != a.this.h) {
            dVar.b(split);
            throw null;
        }
        for (int i2 = 0; i2 < split.length; i2++) {
            try {
                dVar.f1281b[i2] = Long.parseLong(split[i2]);
            } catch (NumberFormatException unused) {
                dVar.b(split);
                throw null;
            }
        }
    }

    public final synchronized void m() {
        Writer writer = this.j;
        if (writer != null) {
            c(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.d), c.b.a.k.c.f1287a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.h));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d dVar : this.k.values()) {
                bufferedWriter.write(dVar.f != null ? "DIRTY " + dVar.f1280a + '\n' : "CLEAN " + dVar.f1280a + dVar.a() + '\n');
            }
            c(bufferedWriter);
            if (this.f1275c.exists()) {
                n(this.f1275c, this.e, true);
            }
            n(this.d, this.f1275c, false);
            this.e.delete();
            this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f1275c, true), c.b.a.k.c.f1287a));
        } catch (Throwable th) {
            c(bufferedWriter);
            throw th;
        }
    }

    public final void o() {
        while (this.i > this.g) {
            String key = this.k.entrySet().iterator().next().getKey();
            synchronized (this) {
                b();
                d dVar = this.k.get(key);
                if (dVar != null && dVar.f == null) {
                    for (int i = 0; i < this.h; i++) {
                        File file = dVar.f1282c[i];
                        if (file.exists() && !file.delete()) {
                            throw new IOException("failed to delete " + file);
                        }
                        long j = this.i;
                        long[] jArr = dVar.f1281b;
                        this.i = j - jArr[i];
                        jArr[i] = 0;
                    }
                    this.l++;
                    this.j.append((CharSequence) "REMOVE");
                    this.j.append(' ');
                    this.j.append((CharSequence) key);
                    this.j.append('\n');
                    this.k.remove(key);
                    if (h()) {
                        this.n.submit(this.o);
                    }
                }
            }
        }
    }
}
