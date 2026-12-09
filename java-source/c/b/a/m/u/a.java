package c.b.a.m.u;

import android.os.Process;
import c.b.a.m.u.q;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f1345a;

    /* renamed from: b, reason: collision with root package name */
    public final Map<c.b.a.m.m, b> f1346b;

    /* renamed from: c, reason: collision with root package name */
    public final ReferenceQueue<q<?>> f1347c;
    public q.a d;

    /* renamed from: c.b.a.m.u.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0052a implements ThreadFactory {

        /* renamed from: c.b.a.m.u.a$a$a, reason: collision with other inner class name */
        public class RunnableC0053a implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Runnable f1348b;

            public RunnableC0053a(ThreadFactoryC0052a threadFactoryC0052a, Runnable runnable) {
                this.f1348b = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f1348b.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0053a(this, runnable), "glide-active-resources");
        }
    }

    public static final class b extends WeakReference<q<?>> {

        /* renamed from: a, reason: collision with root package name */
        public final c.b.a.m.m f1349a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f1350b;

        /* renamed from: c, reason: collision with root package name */
        public w<?> f1351c;

        public b(c.b.a.m.m mVar, q<?> qVar, ReferenceQueue<? super q<?>> referenceQueue, boolean z) {
            super(qVar, referenceQueue);
            w<?> wVar;
            Objects.requireNonNull(mVar, "Argument must not be null");
            this.f1349a = mVar;
            if (qVar.f1468b && z) {
                wVar = qVar.d;
                Objects.requireNonNull(wVar, "Argument must not be null");
            } else {
                wVar = null;
            }
            this.f1351c = wVar;
            this.f1350b = qVar.f1468b;
        }
    }

    public a(boolean z) {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC0052a());
        this.f1346b = new HashMap();
        this.f1347c = new ReferenceQueue<>();
        this.f1345a = z;
        newSingleThreadExecutor.execute(new c.b.a.m.u.b(this));
    }

    public synchronized void a(c.b.a.m.m mVar, q<?> qVar) {
        b put = this.f1346b.put(mVar, new b(mVar, qVar, this.f1347c, this.f1345a));
        if (put != null) {
            put.f1351c = null;
            put.clear();
        }
    }

    public void b(b bVar) {
        w<?> wVar;
        synchronized (this) {
            this.f1346b.remove(bVar.f1349a);
            if (bVar.f1350b && (wVar = bVar.f1351c) != null) {
                this.d.a(bVar.f1349a, new q<>(wVar, true, false, bVar.f1349a, this.d));
            }
        }
    }
}
