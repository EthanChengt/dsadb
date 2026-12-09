package c.b.a.q.j;

import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import c.b.a.s.j;

/* loaded from: classes.dex */
public abstract class c<T> implements h<T> {

    /* renamed from: b, reason: collision with root package name */
    public final int f1723b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1724c;
    public c.b.a.q.c d;

    public c() {
        if (j.j(RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION)) {
            this.f1723b = RecyclerView.UNDEFINED_DURATION;
            this.f1724c = RecyclerView.UNDEFINED_DURATION;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + RecyclerView.UNDEFINED_DURATION + " and height: " + RecyclerView.UNDEFINED_DURATION);
    }

    @Override // c.b.a.q.j.h
    public final void a(g gVar) {
    }

    @Override // c.b.a.q.j.h
    public void b(Drawable drawable) {
    }

    @Override // c.b.a.q.j.h
    public void d(Drawable drawable) {
    }

    @Override // c.b.a.n.m
    public void e() {
    }

    @Override // c.b.a.q.j.h
    public final c.b.a.q.c f() {
        return this.d;
    }

    @Override // c.b.a.q.j.h
    public final void h(g gVar) {
        ((c.b.a.q.h) gVar).b(this.f1723b, this.f1724c);
    }

    @Override // c.b.a.n.m
    public void i() {
    }

    @Override // c.b.a.q.j.h
    public final void j(c.b.a.q.c cVar) {
        this.d = cVar;
    }

    @Override // c.b.a.n.m
    public void k() {
    }
}
