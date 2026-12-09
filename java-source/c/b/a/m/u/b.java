package c.b.a.m.u;

import c.b.a.m.u.a;
import java.util.Objects;

/* loaded from: classes.dex */
public class b implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f1354b;

    public b(a aVar) {
        this.f1354b = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = this.f1354b;
        Objects.requireNonNull(aVar);
        while (true) {
            try {
                aVar.b((a.b) aVar.f1347c.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
