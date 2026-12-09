package c.b.a.m.u.e0;

import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class a implements ExecutorService {

    /* renamed from: b, reason: collision with root package name */
    public static final long f1406b = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: c, reason: collision with root package name */
    public static volatile int f1407c;

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f1408a;

    /* renamed from: c.b.a.m.u.e0.a$a, reason: collision with other inner class name */
    public static final class ThreadFactoryC0055a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        public final String f1409a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f1410b;

        /* renamed from: c, reason: collision with root package name */
        public int f1411c;

        /* renamed from: c.b.a.m.u.e0.a$a$a, reason: collision with other inner class name */
        public class C0056a extends Thread {
            public C0056a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (ThreadFactoryC0055a.this.f1410b) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    Objects.requireNonNull(ThreadFactoryC0055a.this);
                    ((b.C0057a) b.f1414b).a(th);
                }
            }
        }

        public ThreadFactoryC0055a(String str, b bVar, boolean z) {
            this.f1409a = str;
            this.f1410b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            C0056a c0056a;
            c0056a = new C0056a(runnable, "glide-" + this.f1409a + "-thread-" + this.f1411c);
            this.f1411c = this.f1411c + 1;
            return c0056a;
        }
    }

    public interface b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1413a;

        /* renamed from: b, reason: collision with root package name */
        public static final b f1414b;

        /* renamed from: c.b.a.m.u.e0.a$b$a, reason: collision with other inner class name */
        public class C0057a implements b {
            public void a(Throwable th) {
                if (Log.isLoggable("GlideExecutor", 6)) {
                    Log.e("GlideExecutor", "Request threw uncaught throwable", th);
                }
            }
        }

        static {
            C0057a c0057a = new C0057a();
            f1413a = c0057a;
            f1414b = c0057a;
        }
    }

    public a(ExecutorService executorService) {
        this.f1408a = executorService;
    }

    public static int a() {
        if (f1407c == 0) {
            f1407c = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        return f1407c;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f1408a.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f1408a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f1408a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return this.f1408a.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f1408a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return (T) this.f1408a.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f1408a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f1408a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f1408a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f1408a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f1408a.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.f1408a.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f1408a.submit(callable);
    }

    public String toString() {
        return this.f1408a.toString();
    }
}
