package c.b.a.m.w.f;

import c.b.a.m.u.w;
import java.io.File;
import java.util.Objects;

/* JADX WARN: Incorrect class signature: super class is equals to this class */
/* loaded from: classes.dex */
public class b implements w {

    /* renamed from: b, reason: collision with root package name */
    public final T f1642b;

    /* JADX WARN: Multi-variable type inference failed */
    public b(File file) {
        Objects.requireNonNull(file, "Argument must not be null");
        this.f1642b = file;
    }

    @Override // c.b.a.m.u.w
    public final Object b() {
        return this.f1642b;
    }

    @Override // c.b.a.m.u.w
    public final /* bridge */ /* synthetic */ int c() {
        return 1;
    }

    @Override // c.b.a.m.u.w
    public Class d() {
        return this.f1642b.getClass();
    }

    @Override // c.b.a.m.u.w
    public void e() {
    }
}
