package b.h.g;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    public HandlerThread f788b;

    /* renamed from: c, reason: collision with root package name */
    public Handler f789c;

    /* renamed from: a, reason: collision with root package name */
    public final Object f787a = new Object();
    public Handler.Callback e = new a();
    public int d = 0;

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                f fVar = f.this;
                synchronized (fVar.f787a) {
                    if (!fVar.f789c.hasMessages(1)) {
                        fVar.f788b.quit();
                        fVar.f788b = null;
                        fVar.f789c = null;
                    }
                }
                return true;
            }
            if (i != 1) {
                return true;
            }
            f fVar2 = f.this;
            Runnable runnable = (Runnable) message.obj;
            Objects.requireNonNull(fVar2);
            runnable.run();
            synchronized (fVar2.f787a) {
                fVar2.f789c.removeMessages(0);
                Handler handler = fVar2.f789c;
                handler.sendMessageDelayed(handler.obtainMessage(0), 10000);
            }
            return true;
        }
    }

    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AtomicReference f791b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Callable f792c;
        public final /* synthetic */ ReentrantLock d;
        public final /* synthetic */ AtomicBoolean e;
        public final /* synthetic */ Condition f;

        public b(f fVar, AtomicReference atomicReference, Callable callable, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
            this.f791b = atomicReference;
            this.f792c = callable;
            this.d = reentrantLock;
            this.e = atomicBoolean;
            this.f = condition;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f791b.set(this.f792c.call());
            } catch (Exception unused) {
            }
            this.d.lock();
            try {
                this.e.set(false);
                this.f.signal();
            } finally {
                this.d.unlock();
            }
        }
    }

    public interface c<T> {
        void a(T t);
    }

    public f(String str, int i, int i2) {
    }

    public final void a(Runnable runnable) {
        synchronized (this.f787a) {
            if (this.f788b == null) {
                HandlerThread handlerThread = new HandlerThread("fonts", 10);
                this.f788b = handlerThread;
                handlerThread.start();
                this.f789c = new Handler(this.f788b.getLooper(), this.e);
                this.d++;
            }
            this.f789c.removeMessages(0);
            Handler handler = this.f789c;
            handler.sendMessage(handler.obtainMessage(1, runnable));
        }
    }

    public <T> T b(Callable<T> callable, int i) {
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition newCondition = reentrantLock.newCondition();
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        a(new b(this, atomicReference, callable, reentrantLock, atomicBoolean, newCondition));
        reentrantLock.lock();
        try {
            if (!atomicBoolean.get()) {
                return (T) atomicReference.get();
            }
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            do {
                try {
                    nanos = newCondition.awaitNanos(nanos);
                } catch (InterruptedException unused) {
                }
                if (!atomicBoolean.get()) {
                    return (T) atomicReference.get();
                }
            } while (nanos > 0);
            throw new InterruptedException("timeout");
        } finally {
            reentrantLock.unlock();
        }
    }
}
