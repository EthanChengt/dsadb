package b.f.a.h;

import b.f.a.h.c;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public int f686a;

    /* renamed from: b, reason: collision with root package name */
    public int f687b;

    /* renamed from: c, reason: collision with root package name */
    public int f688c;
    public int d;
    public ArrayList<a> e = new ArrayList<>();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public c f689a;

        /* renamed from: b, reason: collision with root package name */
        public c f690b;

        /* renamed from: c, reason: collision with root package name */
        public int f691c;
        public c.a d;
        public int e;

        public a(c cVar) {
            this.f689a = cVar;
            this.f690b = cVar.d;
            this.f691c = cVar.b();
            this.d = cVar.g;
            this.e = cVar.h;
        }
    }

    public m(d dVar) {
        this.f686a = dVar.I;
        this.f687b = dVar.J;
        this.f688c = dVar.n();
        this.d = dVar.h();
        ArrayList<c> arrayList = dVar.B;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.e.add(new a(arrayList.get(i)));
        }
    }
}
