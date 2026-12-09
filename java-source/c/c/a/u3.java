package c.c.a;

/* loaded from: classes.dex */
public class u3 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v3 f1940b;

    public u3(v3 v3Var) {
        this.f1940b = v3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!this.f1940b.j) {
            try {
                Thread.sleep(10L);
                v3.b(this.f1940b);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
